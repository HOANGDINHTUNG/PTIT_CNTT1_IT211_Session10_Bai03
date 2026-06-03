package com.re.bai03.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceAspect {

    @Around("execution(* com.re.bai03.service.InventoryService.*(..))")
    public Object monitorPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long start = System.currentTimeMillis();
        
        try {
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - start;
            
            log.info("Hàm {} chạy mất {} ms.", methodName, executionTime);
            
            if (executionTime > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms).", methodName, executionTime);
            }
            
            return result;
        } catch (IllegalArgumentException | IllegalStateException e) {
            log.warn("Lỗi nghiệp vụ tại hàm {}: {}", methodName, e.getMessage());
            throw e;
        } catch (DataAccessException e) {
            log.error("Lỗi hệ thống/Database tại hàm {}: {}", methodName, e.getMessage(), e);
            throw e;
        } catch (Throwable e) {
            log.error("Lỗi không xác định tại hàm {}: {}", methodName, e.getMessage(), e);
            throw e;
        }
    }
}

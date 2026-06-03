package com.re.bai03.repository;

import com.re.bai03.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);
    
    List<Product> findByQuantityLessThan(Long limit);
    
    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :qty WHERE p.sku = :sku AND p.quantity >= :qty")
    int exportProduct(@Param("sku") String sku, @Param("qty") Long qty);
}

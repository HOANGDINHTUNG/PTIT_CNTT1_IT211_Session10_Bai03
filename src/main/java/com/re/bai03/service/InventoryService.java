package com.re.bai03.service;

import com.re.bai03.entity.Product;
import com.re.bai03.entity.WarehouseKeeper;
import com.re.bai03.repository.ProductRepository;
import com.re.bai03.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    @Transactional
    public Product importProduct(String sku, Long quantity, Long keeperId) {
        // Validate keeper
        WarehouseKeeper keeper = keeperRepository.findById(keeperId)
                .orElseThrow(() -> new IllegalArgumentException("Warehouse keeper not found with ID: " + keeperId));

        // Find or create product (though the prompt suggests finding by SKU and increasing quantity)
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with SKU: " + sku));

        product.setQuantity(product.getQuantity() + quantity);
        return productRepository.save(product);
    }

    @Transactional
    public void exportProduct(String sku, Long quantity, Long keeperId) {
        // Validate keeper
        keeperRepository.findById(keeperId)
                .orElseThrow(() -> new IllegalArgumentException("Warehouse keeper not found with ID: " + keeperId));

        // Check stock before export
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with SKU: " + sku));
        
        if (product.getQuantity() < quantity) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        // Optimized update
        int updatedRows = productRepository.exportProduct(sku, quantity);
        if (updatedRows == 0) {
            // This could happen if quantity changed between check and update (concurrency)
            throw new IllegalStateException("Số lượng xuất hàng vượt quá tồn kho hiện tại (Concurrent error)!");
        }
    }

    public List<Product> getLowStockProducts() {
        // Simulate some processing time for performance monitoring if needed
        return productRepository.findByQuantityLessThan(5L);
    }
}

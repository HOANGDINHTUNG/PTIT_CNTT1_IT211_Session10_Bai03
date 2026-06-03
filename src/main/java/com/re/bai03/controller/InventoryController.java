package com.re.bai03.controller;

import com.re.bai03.entity.Product;
import com.re.bai03.service.InventoryService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping("/import")
    public Product importProduct(@RequestBody InventoryRequest request) {
        return inventoryService.importProduct(request.getSku(), request.getQuantity(), request.getKeeperId());
    }

    @PostMapping("/export")
    public ResponseEntity<String> exportProduct(@RequestBody InventoryRequest request) {
        inventoryService.exportProduct(request.getSku(), request.getQuantity(), request.getKeeperId());
        return ResponseEntity.ok("Export successful");
    }

    @GetMapping("/low-stock")
    public List<Product> getLowStock() {
        return inventoryService.getLowStockProducts();
    }

    @Data
    public static class InventoryRequest {
        private String sku;
        private Long quantity;
        private Long keeperId;
    }
}

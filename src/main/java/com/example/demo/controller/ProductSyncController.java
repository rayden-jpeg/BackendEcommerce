// src/main/java/com/example/demo/controller/ProductSyncController.java
package com.example.demo.controller;

import com.example.demo.service.ProductSyncService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class ProductSyncController {

    private final ProductSyncService productSyncService;

    @PostMapping("/sync-products")
    public ResponseEntity<String> syncProducts() {
        int count = productSyncService.syncProducts();
        return ResponseEntity.ok("Berhasil sync " + count + " produk.");
    }
}
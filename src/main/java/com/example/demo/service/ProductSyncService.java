// src/main/java/com/example/demo/service/ProductSyncService.java
package com.example.demo.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.DummyProductResponse;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductSyncService {

    private final ProductRepository productRepository;
    private final RestTemplate restTemplate;

    private static final String DUMMY_API = "https://dummyjson.com/products?limit=100";

    public int syncProducts() {
        log.info("Mulai sync produk dari DummyJSON...");

        DummyProductResponse response = restTemplate.getForObject(
            DUMMY_API, DummyProductResponse.class
        );

        if (response == null || response.getProducts() == null) {
            throw new RuntimeException("Gagal fetch data dari DummyJSON");
        }

        List<Product> products = response.getProducts().stream().map(dp -> {
            Product p = new Product();
            p.setId(dp.getId());
            p.setName(dp.getTitle());
            p.setDescription(dp.getDescription());
            p.setPrice(BigDecimal.valueOf(dp.getPrice()));
            p.setStock(dp.getStock());
            p.setCategory(dp.getCategory());
            return p;
        }).collect(Collectors.toList());

        // saveAll pakai upsert — kalau ID sudah ada, update; kalau belum, insert
        productRepository.saveAll(products);

        log.info("Sync selesai: {} produk disimpan.", products.size());
        return products.size();
    }
}
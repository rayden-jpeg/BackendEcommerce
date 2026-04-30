// src/main/java/com/example/demo/dto/DummyProductResponse.java
package com.example.demo.dto;

import java.util.List;

import lombok.Data;

@Data
public class DummyProductResponse {
    private List<DummyProduct> products;
    private int total;
    private int skip;
    private int limit;

    @Data
    public static class DummyProduct {
        private Long id;
        private String title;
        private String description;
        private double price;
        private int stock;
        private String category;
    }
}
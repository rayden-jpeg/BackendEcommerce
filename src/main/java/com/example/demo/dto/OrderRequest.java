// src/main/java/com/yourapp/dto/OrderRequest.java
package com.example.demo.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderRequest {
    private String recipientName;
    private String phone;
    private String shippingAddress;
    private List<OrderItemRequest> items;

    @Data
    public static class OrderItemRequest {
        private Long productId;
        private Integer quantity;
    }
}
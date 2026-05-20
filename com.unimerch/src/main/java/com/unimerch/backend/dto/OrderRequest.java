package com.unimerch.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {
    private String userEmail;
    private String pickupLocation;
    private String pickupDate;
    private Double total;
    private Long clubId;
    private List<OrderItemRequest> items;

    @Data
    public static class OrderItemRequest {
        private String productName;
        private String size;
        private Integer quantity;
        private Double price;
    }
}
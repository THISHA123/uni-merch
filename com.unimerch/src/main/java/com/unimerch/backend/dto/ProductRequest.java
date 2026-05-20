package com.unimerch.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class ProductRequest {
    private String name;
    private Double price;
    private String imageUrl;
    private List<String> sizes;
    private Long clubId;
}
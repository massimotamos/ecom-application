package com.app.ecom.dto;

import lombok.Data;

@Data
public class ProductRequest {

    private Long Id;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private Integer stockQuantity;
    private String category;
    private String brand;
    private Boolean active;
}

package com.app.orderservice.dto;

import lombok.Data;

@Data
public class ProductResponse {
    private Long id;
    private String name;
    private Double price;
    private Integer stockQuantity;
    private Boolean active;
}

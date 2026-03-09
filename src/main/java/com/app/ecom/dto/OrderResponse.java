package com.app.ecom.dto;


import com.app.ecom.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponse {
    private Long Id;
    private BigDecimal price;
    private OrderStatus status;
    private List<OrderItemDTO> items;
    private LocalDateTime createdAt;

    /*
    public OrderResponse(Long id, BigDecimal totalAmount, List<OrderItemDTO> list, LocalDateTime createdAt) {

    } */
}

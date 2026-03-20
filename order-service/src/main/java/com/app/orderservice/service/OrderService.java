package com.app.orderservice.service;

import com.app.orderservice.client.UserServiceClient;
import com.app.orderservice.dto.OrderItemDTO;
import com.app.orderservice.dto.OrderResponse;
import com.app.orderservice.model.CartItem;
import com.app.orderservice.model.Order;
import com.app.orderservice.model.OrderItem;
import com.app.orderservice.model.OrderStatus;
import com.app.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartService cartService;
    private final UserServiceClient userServiceClient;
    private final OrderRepository orderRepository;

    public Optional<OrderResponse> createOrder(String userIdHeader) {
        Long userId = Long.valueOf(userIdHeader);
        if (userServiceClient.getUser(userId).isEmpty()) {
            return Optional.empty();
        }

        List<CartItem> cartItems = cartService.getCartEntities(userId);
        if (cartItems.isEmpty()) {
            return Optional.empty();
        }

        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = new Order();
        order.setUserId(userId);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);

        List<OrderItem> orderItems = cartItems.stream()
                .map(item -> new OrderItem(
                        null,
                        item.getProductId(),
                        item.getProductName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getLineTotal(),
                        order
                ))
                .toList();

        order.setItems(orderItems);
        Order savedOrder = orderRepository.save(order);
        cartService.clearCart(userId);
        return Optional.of(mapToResponse(savedOrder));
    }

    private OrderResponse mapToResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getUserId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getItems().stream()
                        .map(item -> new OrderItemDTO(
                                item.getId(),
                                item.getProductId(),
                                item.getProductName(),
                                item.getQuantity(),
                                item.getUnitPrice(),
                                item.getLineTotal()
                        ))
                        .toList(),
                order.getCreatedAt()
        );
    }
}

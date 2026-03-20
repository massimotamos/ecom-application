package com.app.orderservice.service;

import com.app.orderservice.client.ProductServiceClient;
import com.app.orderservice.client.UserServiceClient;
import com.app.orderservice.dto.CartItemRequest;
import com.app.orderservice.dto.CartItemResponse;
import com.app.orderservice.dto.ProductResponse;
import com.app.orderservice.model.CartItem;
import com.app.orderservice.repository.CartItemRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductServiceClient productServiceClient;
    private final UserServiceClient userServiceClient;

    public boolean addToCart(String userIdHeader, CartItemRequest request) {
        Long userId = Long.valueOf(userIdHeader);
        if (request.getQuantity() == null || request.getQuantity() <= 0) {
            return false;
        }

        if (userServiceClient.getUser(userId).isEmpty()) {
            return false;
        }

        ProductResponse product = productServiceClient.getProduct(request.getProductId()).orElse(null);
        if (product == null || Boolean.FALSE.equals(product.getActive()) || product.getStockQuantity() < request.getQuantity()) {
            return false;
        }

        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(userId, request.getProductId())
                .orElseGet(CartItem::new);

        int quantity = request.getQuantity();
        if (cartItem.getId() != null) {
            quantity += cartItem.getQuantity();
        }

        if (product.getStockQuantity() < quantity) {
            return false;
        }

        cartItem.setUserId(userId);
        cartItem.setProductId(product.getId());
        cartItem.setProductName(product.getName());
        cartItem.setQuantity(quantity);
        cartItem.setUnitPrice(BigDecimal.valueOf(product.getPrice()));
        cartItem.setLineTotal(cartItem.getUnitPrice().multiply(BigDecimal.valueOf(quantity)));
        cartItemRepository.save(cartItem);
        return true;
    }

    public boolean deleteItemFromCart(String userIdHeader, Long productId) {
        Long userId = Long.valueOf(userIdHeader);
        if (cartItemRepository.findByUserIdAndProductId(userId, productId).isEmpty()) {
            return false;
        }
        cartItemRepository.deleteByUserIdAndProductId(userId, productId);
        return true;
    }

    public List<CartItemResponse> getCart(String userIdHeader) {
        Long userId = Long.valueOf(userIdHeader);
        return cartItemRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<CartItem> getCartEntities(Long userId) {
        return cartItemRepository.findByUserId(userId);
    }

    public void clearCart(Long userId) {
        cartItemRepository.deleteByUserId(userId);
    }

    private CartItemResponse mapToResponse(CartItem item) {
        CartItemResponse response = new CartItemResponse();
        response.setId(item.getId());
        response.setUserId(item.getUserId());
        response.setProductId(item.getProductId());
        response.setProductName(item.getProductName());
        response.setQuantity(item.getQuantity());
        response.setUnitPrice(item.getUnitPrice());
        response.setLineTotal(item.getLineTotal());
        response.setCreatedAt(item.getCreatedAt());
        response.setUpdatedAt(item.getUpdatedAt());
        return response;
    }
}

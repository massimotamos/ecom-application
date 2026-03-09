package com.app.ecom.service;

import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.dto.CartItemResponse;
import com.app.ecom.model.CartItem;
import com.app.ecom.model.Product;
import com.app.ecom.model.User;
import com.app.ecom.repository.CartItemRepository;
import com.app.ecom.repository.ProductRepository;
import com.app.ecom.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
    private Long productId;
    private Integer quantity;

    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    public boolean addToCart(String userId, CartItemRequest request) {
        productId = request.getProductId();
        quantity = request.getQuantity();
        // Look for product
        Optional<Product> productOpt = productRepository.findById(request.getProductId());
        if (productOpt.isEmpty())
            return false;

        Product product = productOpt.get();
        if (product.getStockQuantity() < request.getQuantity())
            return false;

        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
        if (userOpt.isEmpty())
            return false;

        User user = userOpt.get();

        CartItem existingCartItem = cartItemRepository.findByUserAndProduct(user, product);
        if (existingCartItem != null) {
            //update quantity
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());
            existingCartItem.setPrice(BigDecimal.valueOf(product.getPrice() * request.getQuantity()));
            cartItemRepository.save(existingCartItem);
        } else {
            // create new cart Item
            existingCartItem = new CartItem();
            existingCartItem.setUser(user);
            existingCartItem.setProduct(product);
            existingCartItem.setQuantity(request.getQuantity());
            existingCartItem.setPrice(BigDecimal.valueOf(product.getPrice() * request.getQuantity()));
            cartItemRepository.save(existingCartItem);
        }
        return true;
    }

    public boolean deleteItemFromCart(String userId, Long productId) {
        // Look for product
        Optional<Product> productOpt = productRepository.findById(productId);
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
        /*
        if (productOpt.isEmpty())
            return false;

        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
        if (userOpt.isEmpty())
            return false;

        userOpt.flatMap(user ->
                productOpt.map(product -> {
                    cartItemRepository.deleteByUserAndProduct(user, product);
                    return true;
                })
        );
        */

        if (productOpt.isPresent() && userOpt.isPresent()) {
            cartItemRepository.deleteByUserAndProduct(userOpt.get(), productOpt.get());
            return true;
        }

        return false;
    }

    public List<CartItem> getCart(String userId) {
        //Optional<User> userOpt = userRepository.findById(userId);
        //Optional<CartItem> cartItemOpt = cartItemRepository.findById(userOpt.get().getId());

        return userRepository.findById(Long.valueOf(userId))
                .map(cartItemRepository::findByUser)
                .orElseGet(List::of);

        /* CODE ABOVE is equivalent to:
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));

            if (userOpt.isPresent()) {
                User user = userOpt.get();
                return cartItemRepository.findByUser(user);
            } else {
                return List.of();
            }
         */
    }

    public void clearCart(String userId) {
        userRepository.findById(Long.valueOf(userId))
                .ifPresent(cartItemRepository::deleteByUser);
    }
}

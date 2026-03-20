package com.app.orderservice.client;

import com.app.orderservice.dto.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductServiceClient {

    private final RestClient productRestClient;

    public Optional<ProductResponse> getProduct(Long productId) {
        try {
            ProductResponse response = productRestClient.get()
                    .uri("/api/products/{id}", productId)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (request, httpResponse) -> {
                        throw new RestClientResponseException(
                                "Product not found",
                                httpResponse.getStatusCode().value(),
                                httpResponse.getStatusText(),
                                httpResponse.getHeaders(),
                                null,
                                null
                        );
                    })
                    .body(ProductResponse.class);
            return Optional.ofNullable(response);
        } catch (RestClientResponseException ex) {
            return Optional.empty();
        }
    }
}

package com.app.orderservice.client;

import com.app.orderservice.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserServiceClient {

    private final RestClient userRestClient;

    public Optional<UserResponse> getUser(Long userId) {
        try {
            UserResponse response = userRestClient.get()
                    .uri("/api/users/{id}", userId)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (request, httpResponse) -> {
                        throw new RestClientResponseException(
                                "User not found",
                                httpResponse.getStatusCode().value(),
                                httpResponse.getStatusText(),
                                httpResponse.getHeaders(),
                                null,
                                null
                        );
                    })
                    .body(UserResponse.class);
            return Optional.ofNullable(response);
        } catch (RestClientResponseException ex) {
            return Optional.empty();
        }
    }
}

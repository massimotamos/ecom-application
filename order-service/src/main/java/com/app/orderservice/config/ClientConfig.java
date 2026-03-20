package com.app.orderservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientConfig {

    @Bean
    RestClient productRestClient(RestClient.Builder builder,
                                 @Value("${services.product-service.url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }

    @Bean
    RestClient userRestClient(RestClient.Builder builder,
                              @Value("${services.user-service.url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }
}

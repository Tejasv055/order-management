package com.warehouse.order.client;

import com.warehouse.order.dto.ProductResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;

@Component
public class ProductClient {

    private final RestClient restClient;

    public ProductClient() {
        this.restClient = RestClient.builder()
                                    .baseUrl("http://localhost:8080")
                                    .build();
    }

    public ProductResponse getProduct(Long productId) {
        return restClient.get()
                         .uri("/api/product/{id}", productId)
                         .retrieve()
                         .body(ProductResponse.class);
    }

}

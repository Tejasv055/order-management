package com.warehouse.order.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

@Getter
public class OrderItemRequest {
    @NotNull
    Long productId;

    @NotNull
    @Positive
    Integer quantity;
}

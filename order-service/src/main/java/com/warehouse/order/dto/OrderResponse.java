package com.warehouse.order.dto;

import com.warehouse.order.domain.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Setter
@AllArgsConstructor
public class OrderResponse {
    private Long                    id;

    private String                  customerName;

    private BigDecimal              totalAmount;

    private OrderStatus             status;

    private List<OrderItemResponse> items;
}

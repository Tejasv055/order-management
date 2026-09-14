package com.warehouse.payment.event;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class OrderCreatedEvent {
    private Long                 orderId;

    private BigDecimal           totalAmount;

    private List<OrderItemEvent> items;
}

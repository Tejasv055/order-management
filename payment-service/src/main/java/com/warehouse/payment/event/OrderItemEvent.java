package com.warehouse.payment.event;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class OrderItemEvent {
    private Long       productId;

    private Integer    quantity;

    private BigDecimal price;
}

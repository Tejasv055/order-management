package com.warehouse.payment.event;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PaymentResultEvent {
    private Long orderId;

    private String status;

    public PaymentResultEvent(Long orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }
}

package com.warehouse.notification.event;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PaymentResultEvent {
    private Long   orderId;

    private String status;
}

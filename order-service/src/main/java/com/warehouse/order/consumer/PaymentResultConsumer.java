package com.warehouse.order.consumer;

import com.warehouse.order.event.PaymentResultEvent;

import com.warehouse.order.service.OrderService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Slf4j
public class PaymentResultConsumer {
    private final OrderService orderService;

    @KafkaListener(
        topics = "payment-successful",
        groupId = "order-service"
    )
    public void consume(final PaymentResultEvent event) {
        log.info(
            "Received payment for order: {}",
            event.getOrderId()
                );

        orderService.updatePaymentStatus(event.getOrderId(), event.getStatus());
    }
}

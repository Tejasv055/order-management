package com.warehouse.payment.consumer;

import com.warehouse.payment.event.OrderCreatedEvent;
import com.warehouse.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedConsumer {
    private final PaymentService paymentService;

    @KafkaListener(
        topics = "order-created",
        groupId = "payment-service"
    )
    public void consume(OrderCreatedEvent event) {
        log.info(
            "Received OrderCreated event for order: {}",
            event.getOrderId()
                );
        paymentService.processPayment(event);
    }

}

package com.warehouse.notification.consumer;

import com.warehouse.notification.event.PaymentResultEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PaymentNotificationConsumer {
    @KafkaListener(
        topics = "payment-successful",
        groupId = "notification-service"
    )
    public void consume(final PaymentResultEvent event) {
        log.info("Sending payment notification for "
                     + "order: {}", event.getOrderId());
    }
}

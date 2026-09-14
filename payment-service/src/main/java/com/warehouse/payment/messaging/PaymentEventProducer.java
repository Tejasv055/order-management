package com.warehouse.payment.messaging;

import com.warehouse.payment.event.PaymentResultEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentEventProducer {
    private static final String PAYMENT_SUCCESSFUL_TOPIC =
        "payment-successful";

    private final KafkaTemplate<String, PaymentResultEvent> kafkaTemplate;


    public void publishPaymentSuccessful(final Long orderId) {
        final var event = new PaymentResultEvent(orderId, "SUCCESS");

        kafkaTemplate.send(
            PAYMENT_SUCCESSFUL_TOPIC,
            String.valueOf(orderId),
            event);

        log.info("Published PaymentSuccessful event for order: {}",
                 orderId);
    }

}

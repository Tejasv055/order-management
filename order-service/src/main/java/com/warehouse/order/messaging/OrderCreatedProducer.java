package com.warehouse.order.messaging;

import com.warehouse.order.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderCreatedProducer {
    private static final String ORDER_CREATED_TOPIC = "order-created";

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public void publishOrderCreated(OrderCreatedEvent event) {
        kafkaTemplate.send(
            ORDER_CREATED_TOPIC,
            String.valueOf(event.getOrderId()), event);

        log.info(
            "Published OrderCreated event for order: {}",
            event.getOrderId()
                );
    }
}

package com.warehouse.payment.service;

import com.warehouse.payment.domain.Payment;
import com.warehouse.payment.domain.PaymentStatus;
import com.warehouse.payment.event.OrderCreatedEvent;
import com.warehouse.payment.messaging.PaymentEventProducer;
import com.warehouse.payment.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository    paymentRepository;

    private final PaymentEventProducer producer;

    @Transactional
    public Payment processPayment(OrderCreatedEvent event) {

        Payment payment = new Payment(
            event.getOrderId(),
            event.getTotalAmount(),
            PaymentStatus.SUCCESS
        );

        final var savedPayment = paymentRepository.save(payment);
        producer.publishPaymentSuccessful(savedPayment.getOrderId());

        return savedPayment;
    }
}

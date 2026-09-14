package com.warehouse.order.service;

import com.warehouse.order.client.ProductClient;
import com.warehouse.order.domain.Order;
import com.warehouse.order.domain.OrderItem;
import com.warehouse.order.domain.OrderStatus;
import com.warehouse.order.dto.OrderRequest;
import com.warehouse.order.dto.OrderResponse;
import com.warehouse.order.event.OrderCreatedEvent;
import com.warehouse.order.mapper.OrderMapper;
import com.warehouse.order.messaging.OrderCreatedProducer;
import com.warehouse.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final ProductClient        productClient;
    private final OrderCreatedProducer kafkaProducer;

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {

        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (var itemRequest : request.getItems()) {

            var product = productClient.getProduct(
                itemRequest.getProductId()
                                                  );

            if (product.getStock() < itemRequest.getQuantity()) {
                throw new RuntimeException(
                    "Insufficient stock for product: "
                        + product.getId()
                );
            }

            BigDecimal itemTotal = product.getPrice()
                                          .multiply(
                                              BigDecimal.valueOf(
                                                  itemRequest.getQuantity()
                                                                )
                                                   );

            OrderItem orderItem = orderMapper.toOrderItem(
                itemRequest,
                product.getPrice()
                                                         );

            orderItems.add(orderItem);

            totalAmount = totalAmount.add(itemTotal);
        }

        Order order = orderMapper.toOrder(
            request,
            orderItems,
            totalAmount
                                         );

        Order savedOrder = orderRepository.save(order);

        final var event = new OrderCreatedEvent(
            savedOrder.getId(),
            savedOrder.getTotalAmount()
        );

        kafkaProducer.publishOrderCreated(event);

        return orderMapper.toResponse(savedOrder);
    }

    public OrderResponse getOrder(Long id) {

        Order order = orderRepository.findById(id)
                                     .orElseThrow(() ->
                                                      new RuntimeException("Order not found: " + id)
                                                 );

        return orderMapper.toResponse(order);
    }

    @Transactional
    public void updatePaymentStatus(
        Long orderId,
        String paymentStatus) {

        Order order = orderRepository.findById(orderId)
                                     .orElseThrow(() ->
                                                      new RuntimeException(
                                                          "Order not found: " + orderId
                                                      )
                                                 );

        if ("SUCCESS".equals(paymentStatus)) {
            order.setStatus(OrderStatus.PAID);
        } else {
            order.setStatus(OrderStatus.FAILED);
        }

        orderRepository.save(order);

        log.info(
            "Order {} payment status updated to {}",
            orderId,
            order.getStatus()
                );
    }
}

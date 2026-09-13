package com.warehouse.order.mapper;

import com.warehouse.order.domain.Order;
import com.warehouse.order.domain.OrderItem;
import com.warehouse.order.domain.OrderStatus;
import com.warehouse.order.dto.OrderItemRequest;
import com.warehouse.order.dto.OrderItemResponse;
import com.warehouse.order.dto.OrderRequest;
import com.warehouse.order.dto.OrderResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class OrderMapper {

    public OrderItem toOrderItem(
        OrderItemRequest request,
        BigDecimal price) {
        return new OrderItem(
            request.getProductId(),
            request.getQuantity(),
            price
        );
    }

    public Order toOrder(
        OrderRequest request,
        List<OrderItem> items,
        BigDecimal totalAmount
                        ) {
        return new Order(
            request.getCustomerName(),
            totalAmount,
            OrderStatus.PAYMENT_PENDING,
            items
        );
    }

    public OrderResponse toResponse(Order order) {
        List<OrderItemResponse> items = order.getItems()
                                             .stream()
                                             .map(item -> new OrderItemResponse(
                                                 item.getProductId(),
                                                 item.getQuantity(),
                                                 item.getPrice()
                                             ))
                                             .toList();

        return new OrderResponse(
            order.getId(),
            order.getCustomerName(),
            order.getTotalAmount(),
            order.getStatus(),
            items
        );
    }

}

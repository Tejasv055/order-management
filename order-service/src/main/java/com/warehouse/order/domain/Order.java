package com.warehouse.order.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String customerName;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private OrderStatus status;

    @OneToMany(
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    @JoinColumn(
        name = "order_id"
    )
    private List<OrderItem> items;

    public Order(
        String customerName,
        BigDecimal totalAmount,
        OrderStatus status,
        List<OrderItem> items) {

        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.status = status;
        this.items = items;
    }

    public void setStatus(final OrderStatus status) {
        this.status = status;
    }
}

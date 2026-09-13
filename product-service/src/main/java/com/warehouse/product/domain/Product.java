package com.warehouse.product.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "product")
@NoArgsConstructor
@Getter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, unique = true, length = 60)
    private String sku;

    @Column(length = 500)
    private String description;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stock;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ProductStatus status;

    public Product(String name,
                   String sku,
                   String description,
                   BigDecimal price,
                   Integer stock,
                   ProductStatus status) {
        this.name = name;
        this.sku = sku;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.status = status;
    }

    public void setName(final String name) {
        this.name = name;
    }
    public void setSku(final String sku) {
        this.sku = sku;
    }
    public void setDescription(final String description) {
        this.description = description;
    }
    public void setPrice(final BigDecimal price) {
        this.price = price;
    }
    public void setStock(final Integer stock) {
        this.stock = stock;
    }
    public void setStatus(final ProductStatus status) {
        this.status = status;
    }
}

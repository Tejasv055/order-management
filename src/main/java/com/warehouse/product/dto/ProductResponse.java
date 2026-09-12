package com.warehouse.product.dto;

import com.warehouse.product.domain.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
public class ProductResponse {
    private Long id;

    private String name;

    private String sku;

    private String description;

    private BigDecimal price;

    private Integer stock;

    private ProductStatus status;
}

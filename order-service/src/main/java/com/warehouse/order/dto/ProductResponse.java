package com.warehouse.order.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class ProductResponse {
    private Long id;

    private String name;

    private String sku;

    private String description;

    private BigDecimal price;

    private Integer stock;

    private String status;

}

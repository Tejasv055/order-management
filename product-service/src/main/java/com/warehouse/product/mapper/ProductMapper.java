package com.warehouse.product.mapper;

import com.warehouse.product.domain.Product;
import com.warehouse.product.dto.ProductRequest;
import com.warehouse.product.dto.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {
        return new Product(
            request.getName(),
            request.getSku(),
            request.getDescription(),
            request.getPrice(),
            request.getStock(),
            request.getStatus()
        );
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getSku(),
            product.getDescription(),
            product.getPrice(),
            product.getStock(),
            product.getStatus()
        );
    }
}

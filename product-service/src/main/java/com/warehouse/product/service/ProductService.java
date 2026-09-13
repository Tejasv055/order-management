package com.warehouse.product.service;

import com.warehouse.product.dto.ProductRequest;
import com.warehouse.product.dto.ProductResponse;
import com.warehouse.product.exception.ProductNotFoundException;
import com.warehouse.product.mapper.ProductMapper;
import com.warehouse.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    public ProductResponse saveProduct(final ProductRequest request) {
        final var productInfo = productMapper.toEntity(request);

        final var savedProduct = productRepository.save(productInfo);

        return productMapper.toResponse(savedProduct);
    }

    public ProductResponse getProduct(final Long id) {
        final var product = productRepository.findById(id);

        if (product.isEmpty()) {
            throw new ProductNotFoundException("Product Not Found" + id);
        }

        return productMapper.toResponse(product.get());
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream().map(
            productMapper::toResponse).toList();
    }

    public ProductResponse updateProduct(final Long id,
                                         final ProductRequest request) {
        final var product = productRepository.findById(id);

        if (product.isEmpty()) {
            throw new ProductNotFoundException("Product Not Found" + id);
        }

        final var productInfo = product.get();

        productInfo.setName(request.getName());
        productInfo.setDescription(request.getDescription());
        productInfo.setSku(request.getSku());
        productInfo.setPrice(request.getPrice());
        productInfo.setStock(request.getStock());
        productInfo.setStatus(request.getStatus());

        final var updated = productRepository.save(productInfo);

        return productMapper.toResponse(updated);

    }

    public void deleteProduct(final Long id) {
        final var product = productRepository.findById(id);

        if (product.isEmpty()) {
            throw new ProductNotFoundException("Product Not Found" + id);
        }

        productRepository.delete(product.get());
    }

}

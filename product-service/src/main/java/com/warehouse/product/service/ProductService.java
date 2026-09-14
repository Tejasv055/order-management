package com.warehouse.product.service;

import com.warehouse.product.dto.ProductRequest;
import com.warehouse.product.dto.ProductResponse;
import com.warehouse.product.exception.ProductNotFoundException;
import com.warehouse.product.mapper.ProductMapper;
import com.warehouse.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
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

    @Cacheable(value = "products", key = "#productId")
    public ProductResponse getProduct(final Long productId) {
        final var product = productRepository.findById(productId);

        if (product.isEmpty()) {
            throw new ProductNotFoundException("Product Not Found" + productId);
        }

        return productMapper.toResponse(product.get());
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream().map(
            productMapper::toResponse).toList();
    }

    @CacheEvict(value = "products", key = "#productId")
    public ProductResponse updateProduct(final Long productId,
                                         final ProductRequest request) {
        final var product = productRepository.findById(productId);

        if (product.isEmpty()) {
            throw new ProductNotFoundException("Product Not Found" + productId);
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

    @CacheEvict(value = "products", key = "#productId")
    public void deleteProduct(final Long productId) {
        final var product = productRepository.findById(productId);

        if (product.isEmpty()) {
            throw new ProductNotFoundException("Product Not Found" + productId);
        }

        productRepository.delete(product.get());
    }

}

package com.warehouse.product.controller;

import com.warehouse.product.dto.ProductRequest;
import com.warehouse.product.dto.ProductResponse;
import com.warehouse.product.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> saveProduct(@Valid @RequestBody final ProductRequest request) {
        final var savedProduct = productService.saveProduct(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable("productId") final Long productId) {
        final var productInfo = productService.getProduct(productId);

        return ResponseEntity.ok(productInfo);
    }

    @GetMapping()
    public ResponseEntity<List<ProductResponse>> getProduct() {
        final var productInfo = productService.getAllProducts();

        return ResponseEntity.ok(productInfo);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable final Long productId,
                                                         @Valid @RequestBody final ProductRequest request) {
        final var updatedProduct = productService.updateProduct(productId, request);

        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable final Long productId) {
        productService.deleteProduct(productId);

        return ResponseEntity.noContent().build();
    }
}

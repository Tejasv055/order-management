package com.warehouse.product.exception;

import com.warehouse.product.domain.Product;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(final String exception) {
        super(exception);
    }


}

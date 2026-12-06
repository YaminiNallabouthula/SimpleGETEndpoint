package com.example.simplegetendpoint;

import lombok.Getter;

@Getter
public class ProductNotFoundException extends RuntimeException {
    private final String sku;

    public ProductNotFoundException(String sku) {
        super("Product not found: " + sku);
        this.sku = sku;
    }

}


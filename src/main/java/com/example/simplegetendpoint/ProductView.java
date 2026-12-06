package com.example.simplegetendpoint;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Product details")
public record ProductView(
        @Schema(example = "SKU-123") String sku,
        @Schema(example = "Wireless Mouse") String name,
        @Schema(example = "799.0") BigDecimal price
) {}

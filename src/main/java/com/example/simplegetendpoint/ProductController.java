package com.example.simplegetendpoint;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/products")
@Validated
@Tag(name = "Products", description = "Product lookup")
class ProductController {
    private final ProductService service;
    private static final String SKU_REGEX = "^[A-Za-z0-9-]{3,20}$";

    ProductController(ProductService service) {
        this.service = service;
    }

    @Operation(
            summary = "Get a product by SKU",
            description = "Returns the product with its price formatted for the caller's locale. "
                    + "Reads are cached for 10 minutes."
    )
    @Parameter(
            in = ParameterIn.HEADER, name = "Accept-Language",
            description = "Locale used for labels and number formatting",
            example = "fr-FR"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product found"),
            @ApiResponse(responseCode = "404", description = "No product with this SKU",
                    content = @Content)
    })
    @GetMapping("/{sku}")
    public ProductView getBySku( @Parameter(description = "Product SKU", example = "SKU-123")
                                                     @PathVariable
                                                    @NotBlank(message = "SKU must not be blank")
                                                    @Pattern(regexp = SKU_REGEX,
                                                            message = "SKU must be 3-20 characters: letters, digits or hyphens")
                                                    String sku) {
        return service.findBySku(sku)
                .orElseThrow(() -> new ProductNotFoundException(sku));
    }
}

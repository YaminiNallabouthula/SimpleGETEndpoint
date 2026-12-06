package com.example.simplegetendpoint;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class OpenApiConfig {

    @Bean
    OpenAPI productApi() {
        return new OpenAPI().info(new Info()
                .title("Product API")
                .description("Look up products by SKU with cached reads and localized pricing")
                .version("v1"));
    }
}

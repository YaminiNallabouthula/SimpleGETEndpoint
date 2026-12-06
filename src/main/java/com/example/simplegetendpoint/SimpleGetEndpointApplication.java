package com.example.simplegetendpoint;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SimpleGetEndpointApplication {

    public static void main(String[] args) {
        SpringApplication.run(SimpleGetEndpointApplication.class, args);
    }

}

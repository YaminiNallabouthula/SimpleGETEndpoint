package com.example.simplegetendpoint;


import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
class ProductService {

//    private static final Map<String, ProductView> DATA =
//            Map.of( "SKU-123", new ProductView("SKU-123", "Wireless Mouse", 799.0),
//                    "SKU-999", new ProductView("SKU-999", "Mechanical Keyboard", 4599.0) );
//
//
//    public Optional<ProductView> findBySku(String sku) {
//        return Optional.ofNullable(DATA.get(sku));
//    }


    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Cacheable(cacheNames = "products", key = "#sku", unless = "#result == null")
    @Transactional(readOnly = true)
    public Optional<ProductView> findBySku(String sku) {
        return repository.findBySku(sku)
                .map(p -> new ProductView(p.getSku(), p.getName(), p.getPrice()));
    }
}

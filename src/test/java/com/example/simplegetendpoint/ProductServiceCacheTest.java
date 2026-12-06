package com.example.simplegetendpoint;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ProductServiceCacheTest {

    private static final String EXISTING_SKU = "SKU-123";   // must exist in your data.sql

    @Autowired
    private ProductService service;

    @Autowired
    private CacheManager cacheManager;

    private CaffeineCache cache;

    @BeforeEach
    void emptyCache() {
        cache = (CaffeineCache) cacheManager.getCache("products");
        cache.clear();
    }

    @Test
    void secondLookupIsServedFromCache() {
        long hitsBefore = cache.getNativeCache().stats().hitCount();

        Optional<ProductView> first = service.findBySku(EXISTING_SKU);
        assertThat(first).isPresent();
        assertThat(cache.getNativeCache().asMap()).containsKey(EXISTING_SKU);

        Optional<ProductView> second = service.findBySku(EXISTING_SKU);

        assertThat(second).isEqualTo(first);
        assertThat(cache.getNativeCache().stats().hitCount()).isEqualTo(hitsBefore + 1);
    }

    @Test
    void missingProductIsNeverCached() {
        assertThat(service.findBySku("XYZ-9999")).isEmpty();

        assertThat(cache.getNativeCache().asMap()).doesNotContainKey("XYZ-9999");
    }
}
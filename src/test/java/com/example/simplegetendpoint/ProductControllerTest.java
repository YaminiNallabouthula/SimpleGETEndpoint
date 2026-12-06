package com.example.simplegetendpoint;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Optional;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    private static final String URL = "/api/v1/products/{sku}";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService service;

    @Test
    void returns200WithProductWhenSkuExists() throws Exception {
        when(service.findBySku("SKU-123"))
                .thenReturn(Optional.of(new ProductView("SKU-123", "Wireless Mouse", new BigDecimal("799.0"))));

        mockMvc.perform(get(URL, "SKU-123"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sku").value("SKU-123"))
                .andExpect(jsonPath("$.name").value("Wireless Mouse"))
                .andExpect(jsonPath("$.price").value(799.0));
    }

    @Test
    void returns404ProblemDetailWhenSkuDoesNotExist() throws Exception {
        when(service.findBySku("XYZ-9999")).thenReturn(Optional.empty());

        mockMvc.perform(get(URL, "XYZ-9999"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.title").value("Product not found"))
                .andExpect(jsonPath("$.code").value("PRODUCT_NOT_FOUND"))
                .andExpect(jsonPath("$.sku").value("XYZ-9999"));
    }

    @Test
    void returns400AndSkipsServiceWhenSkuFormatIsInvalid() throws Exception {
        mockMvc.perform(get(URL, "ab"))                       // too short
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON));

        verifyNoInteractions(service);                        // validation stopped it before the service
    }

    @Test
    void returns500WithoutLeakingInternalsOnUnexpectedError() throws Exception {
        when(service.findBySku("SKU-500")).thenThrow(new IllegalStateException("boom"));

        mockMvc.perform(get(URL, "SKU-500"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON))
                .andExpect(jsonPath("$.code").value("INTERNAL_ERROR"))
                .andExpect(jsonPath("$.errorId").exists())
                .andExpect(jsonPath("$.trace").doesNotExist())
                .andExpect(content().string(not(containsString("boom"))));
    }
}

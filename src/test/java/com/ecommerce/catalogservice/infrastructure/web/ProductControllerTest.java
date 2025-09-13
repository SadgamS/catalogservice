package com.ecommerce.catalogservice.infrastructure.web;

import com.ecommerce.catalogservice.application.ProductService;
import com.ecommerce.catalogservice.domain.model.Product;
import com.ecommerce.catalogservice.infraestructure.web.ProductController;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = ProductController.class)
public class ProductControllerTest {
    @Autowired MockMvc mvc;

    @MockitoBean
    ProductService service;

    @Test
    void createReturns201AndBody() throws Exception {
        var prod = new Product(UUID.randomUUID(), "Teclado", "Mecánico", "SKU-001", new BigDecimal("49.90"), OffsetDateTime.now());
        Mockito.when(service.create(anyString(), anyString(), anyString(), any(BigDecimal.class))).thenReturn(prod);

        var body = """
          {"name":"Teclado","description":"Mecánico","sku":"SKU-001","price":49.90}
        """;

        mvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(prod.getId().toString()))
                .andExpect(jsonPath("$.sku").value("SKU-001"));
    }

    @Test
    void validationErrorReturns400() throws Exception {
        var body = """
          {"name":"","description":"Mecánico","sku":"","price":-1}
        """;
        mvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("validation_failed"));
    }

    @Test
    void listReturnsArray() throws Exception {
        var p = new Product(UUID.randomUUID(), "A", "d", "SKU-1", new BigDecimal("1.00"), OffsetDateTime.now());
        Mockito.when(service.list()).thenReturn(List.of(p));

        mvc.perform(get("/api/v1/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].sku").value("SKU-1"));
    }
}

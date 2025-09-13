package com.ecommerce.catalogservice.integration;

import com.ecommerce.catalogservice.application.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@Testcontainers
public class CatalogServiceIntegrationTest {
    @Container
    static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:16-alpine")
                    .withDatabaseName("catalog_test")
                    .withUsername("catalog")
                    .withPassword("catalog");

    @DynamicPropertySource
    static void datasourceProps(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        // Usamos el perfil test por defecto (application-test.yml se aplica automáticamente)
    }

    @Autowired
    ProductService productService;

    @Test
    void createAndListAgainstRealPostgres() {
        var created = productService.create("Mouse", "Óptico", "SKU-MOU", new BigDecimal("15.99"));
        assertNotNull(created.getId());

        var all = productService.list();
        assertTrue(all.stream().anyMatch(p -> p.getId().equals(created.getId())));
    }

    @Test
    void duplicateSkuShouldFail() {
        productService.create("A", "d", "SKU-DUP", new BigDecimal("10.00"));
        var ex = assertThrows(IllegalArgumentException.class, () ->
                productService.create("B", "d", "SKU-DUP", new BigDecimal("12.00")));
        assertTrue(ex.getMessage().toLowerCase().contains("sku"));
    }
}

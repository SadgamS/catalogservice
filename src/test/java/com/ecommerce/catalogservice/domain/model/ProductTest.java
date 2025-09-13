package com.ecommerce.catalogservice.domain.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    @Test
    void shouldCreateValidProduct() {
        var p = new Product(UUID.randomUUID(), "Teclado", "Mecánico", "SKU-001", new BigDecimal("49.90"), OffsetDateTime.now());
        assertEquals("Teclado", p.getName());
        assertEquals("SKU-001", p.getSku());
        assertTrue(p.getPrice().compareTo(BigDecimal.ZERO) >= 0);
    }

    @Test
    void shouldFailWhenNameBlank() {
        assertThrows(IllegalArgumentException.class, () ->
                new Product(UUID.randomUUID(), " ", "desc", "SKU-001", new BigDecimal("10.00"), OffsetDateTime.now()));
    }

    @Test
    void shouldFailWhenSkuBlank() {
        assertThrows(IllegalArgumentException.class, () ->
                new Product(UUID.randomUUID(), "Teclado", "desc", " ", new BigDecimal("10.00"), OffsetDateTime.now()));
    }

    @Test
    void shouldFailWhenPriceNegative() {
        assertThrows(IllegalArgumentException.class, () ->
                new Product(UUID.randomUUID(), "Teclado", "desc", "SKU-001", new BigDecimal("-1.00"), OffsetDateTime.now()));
    }

    @Test
    void equalsAndHashCodeById() {
        var id = UUID.randomUUID();
        var p1 = new Product(id, "A", "d", "SKU-A", new BigDecimal("1.00"), OffsetDateTime.now());
        var p2 = new Product(id, "B", "d2", "SKU-B", new BigDecimal("2.00"), OffsetDateTime.now());
        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
    }
}

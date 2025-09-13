package com.ecommerce.catalogservice.application;


import com.ecommerce.catalogservice.domain.model.Product;
import com.ecommerce.catalogservice.domain.port.ProductRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.*;

public class ProductServiceUnitTest {
    static class InMemoryProductRepository implements ProductRepositoryPort {
        private final Map<UUID, Product> store = new ConcurrentHashMap<>();

        @Override
        public Product save(Product product) {
            store.put(product.getId(), product);
            return product;
        }

        @Override
        public Optional<Product> findById(UUID id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public List<Product> findAll() {
            return new ArrayList<>(store.values());
        }

        @Override
        public Product update(Product product) {
            store.put(product.getId(), product);
            return product;
        }

        @Override
        public void deleteById(UUID id) {
            store.remove(id);
        }

        @Override
        public boolean existsBySku(String sku) {
            return store.values().stream().anyMatch(p -> p.getSku().equals(sku));
        }
    }

    private ProductService service;

    @BeforeEach
    void setup() {
        service = new ProductService(new InMemoryProductRepository());
    }

    @Test
    void createAndGetAndList() {
        var created = service.create("Teclado", "Mecánico", "SKU-001", new BigDecimal("49.90"));
        assertNotNull(created.getId());
        var fetched = service.get(created.getId());
        assertEquals(created.getId(), fetched.getId());
        var all = service.list();
        assertEquals(1, all.size());
    }

    @Test
    void preventDuplicateSkuOnCreate() {
        service.create("A", "d", "SKU-001", new BigDecimal("1.00"));
        var ex = assertThrows(IllegalArgumentException.class, () ->
                service.create("B", "d", "SKU-001", new BigDecimal("2.00")));
        assertTrue(ex.getMessage().toLowerCase().contains("sku"));
    }

    @Test
    void updateAllowsSameSkuButPreventsChangingToExistingSku() {
        var p1 = service.create("A", "d", "SKU-001", new BigDecimal("1.00"));
        var p2 = service.create("B", "d", "SKU-002", new BigDecimal("2.00"));

        // Mantener mismo SKU OK
        var updated = service.update(p1.getId(), "A+", "d", "SKU-001", new BigDecimal("1.50"));
        assertEquals("A+", updated.getName());

        // Cambiar a SKU existente debe fallar
        var ex = assertThrows(IllegalArgumentException.class, () ->
                service.update(p1.getId(), "A++", "d", "SKU-002", new BigDecimal("1.60")));
        assertTrue(ex.getMessage().toLowerCase().contains("sku"));
    }

    @Test
    void deleteRemovesEntity() {
        var p = service.create("X", "d", "SKU-X", new BigDecimal("3.00"));
        service.delete(p.getId());
        assertThrows(IllegalArgumentException.class, () -> service.get(p.getId()));
    }
}

package com.ecommerce.catalogservice.application;

import com.ecommerce.catalogservice.domain.model.Product;
import com.ecommerce.catalogservice.domain.port.ProductRepositoryPort;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public class ProductService {
    private final ProductRepositoryPort repository;

    public ProductService(ProductRepositoryPort repository) {
        this.repository = repository;
    }

    public Product create(String name, String description, String sku, BigDecimal price) {
        if (repository.existsBySku(sku)) {
            throw new IllegalArgumentException("SKU already exists");
        }
        Product product = new Product(UUID.randomUUID(), name, description, sku, price, OffsetDateTime.now());
        return repository.save(product);
    }

    public Product get(UUID id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found"));
    }

    public List<Product> list() {
        return repository.findAll();
    }

    public Product update(UUID id, String name, String description, String sku, BigDecimal price) {
        Product existing = get(id);
        if (!existing.getSku().equals(sku) && repository.existsBySku(sku)) {
            throw new IllegalArgumentException("SKU already exists");
        }
        Product updated = existing.withUpdated(name, description, sku, price);
        return repository.update(updated);
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }
}

package com.ecommerce.catalogservice.domain.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

public class Product {
    private final UUID id;
    private final String name;
    private final String description;
    private final String sku;
    private final BigDecimal price;
    private final OffsetDateTime createdAt;

    public Product(UUID id, String name, String description, String sku, BigDecimal price, OffsetDateTime createdAt) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name must not be blank");
        if (sku == null || sku.isBlank()) throw new IllegalArgumentException("sku must not be blank");
        if (price == null || price.signum() < 0) throw new IllegalArgumentException("price must be >= 0");
        this.id = id;
        this.name = name;
        this.description = description;
        this.sku = sku;
        this.price = price;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getSku() {
        return sku;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public Product withUpdated(String name, String description, String sku, BigDecimal price) {
        return new Product(this.id, name, description, sku, price, this.createdAt);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product that = (Product) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}

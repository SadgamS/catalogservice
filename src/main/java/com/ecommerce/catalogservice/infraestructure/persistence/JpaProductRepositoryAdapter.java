package com.ecommerce.catalogservice.infraestructure.persistence;

import com.ecommerce.catalogservice.domain.model.Product;
import com.ecommerce.catalogservice.domain.port.ProductRepositoryPort;
import com.ecommerce.catalogservice.infraestructure.persistence.jpa.ProductEntity;
import com.ecommerce.catalogservice.infraestructure.persistence.jpa.ProductJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class JpaProductRepositoryAdapter implements ProductRepositoryPort {
    private final ProductJpaRepository jpa;

    public JpaProductRepositoryAdapter(ProductJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Product save(Product product) {
        return toDomain(jpa.save(toEntity(product)));
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Product update(Product product) {
        return toDomain(jpa.save(toEntity(product)));
    }

    @Override
    public void deleteById(UUID id) {
        jpa.deleteById(id);
    }

    @Override
    public boolean existsBySku(String sku) {
        return jpa.existsBySku(sku);
    }

    private ProductEntity toEntity(Product p) {
        ProductEntity e = new ProductEntity();
        e.setId(p.getId());
        e.setName(p.getName());
        e.setDescription(p.getDescription());
        e.setSku(p.getSku());
        e.setPrice(p.getPrice());
        e.setCreatedAt(p.getCreatedAt());
        return e;
    }

    private Product toDomain(ProductEntity e) {
        return new Product(
                e.getId(),
                e.getName(),
                e.getDescription(),
                e.getSku(),
                e.getPrice(),
                e.getCreatedAt()
        );
    }
}

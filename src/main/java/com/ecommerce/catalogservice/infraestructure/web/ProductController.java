package com.ecommerce.catalogservice.infraestructure.web;

import com.ecommerce.catalogservice.application.ProductService;
import com.ecommerce.catalogservice.domain.model.Product;
import com.ecommerce.catalogservice.infraestructure.web.dto.ProductRequest;
import com.ecommerce.catalogservice.infraestructure.web.dto.ProductResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest req) {
        Product p = service.create(req.getName(), req.getDescription(), req.getSku(), req.getPrice());
        return toResponse(p);
    }

    @GetMapping("/{id}")
    public ProductResponse get(@PathVariable UUID id) {
        return toResponse(service.get(id));
    }

    @GetMapping
    public List<ProductResponse> list() {
        return service.list().stream().map(this::toResponse).toList();
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable UUID id, @Valid @RequestBody ProductRequest req) {
        Product p = service.update(id, req.getName(), req.getDescription(), req.getSku(), req.getPrice());
        return toResponse(p);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }

    private ProductResponse toResponse(Product p) {
        ProductResponse r = new ProductResponse();
        r.setId(p.getId());
        r.setName(p.getName());
        r.setDescription(p.getDescription());
        r.setSku(p.getSku());
        r.setPrice(p.getPrice());
        r.setCreatedAt(p.getCreatedAt());
        return r;
    }
}

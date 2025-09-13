package com.ecommerce.catalogservice.infraestructure.config;

import com.ecommerce.catalogservice.application.ProductService;
import com.ecommerce.catalogservice.domain.port.ProductRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WiringConfig {

    @Bean
    public ProductService productService(ProductRepositoryPort productRepositoryPort) {
        return new ProductService(productRepositoryPort);
    }
}

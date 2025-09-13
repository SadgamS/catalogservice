# Estructura de carpetas (Hexagonal)

```text
src/
├─ main/
│  ├─ java/com/example/catalog/
│  │  ├─ CatalogServiceApplication.java
│  │  ├─ domain/
│  │  │  ├─ model/
│  │  │  │  └─ Product.java
│  │  │  └─ port/
│  │  │     └─ ProductRepositoryPort.java
│  │  ├─ application/
│  │  │  └─ ProductService.java
│  │  └─ infrastructure/
│  │     ├─ config/
│  │     │  └─ WiringConfig.java
│  │     ├─ persistence/
│  │     │  ├─ JpaProductRepositoryAdapter.java
│  │     │  └─ jpa/
│  │     │     ├─ ProductEntity.java
│  │     │     └─ ProductJpaRepository.java
│  │     └─ web/
│  │        ├─ ProductController.java
│  │        ├─ GlobalExceptionHandler.java
│  │        └─ dto/
│  │           ├─ ProductRequest.java
│  │           └─ ProductResponse.java
│  └─ resources/
│     ├─ application.yml
│     ├─ application-local.yml
│     ├─ application-docker.yml
│     └─ db/migration/
│        └─ V1__create_products.sql
└─ test/
   ├─ java/com/example/catalog/
   │  ├─ domain/model/ProductTest.java
   │  ├─ application/ProductServiceUnitTest.java
   │  ├─ infrastructure/web/ProductControllerTest.java
   │  └─ integration/CatalogServiceIntegrationTest.java
   └─ resources/
      └─ application-test.yml
```

Convenciones:
- Dominio y Aplicación sin anotaciones de frameworks.
- Adaptadores en `infrastructure` (web, persistencia, messaging…).
- Configuración separada por perfiles (`application-*.yml`).
- Tests unitarios separan núcleo; integración usa Testcontainers.
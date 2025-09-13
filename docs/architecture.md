# Arquitectura Hexagonal - catalog-service

La arquitectura separa el núcleo (dominio y casos de uso) de los detalles (HTTP, JPA/DB). Los “puertos” definen contratos y los “adaptadores” implementan esos contratos con tecnologías concretas.

```mermaid
flowchart LR
  subgraph Client
    C[REST Client<br/>Postman / Frontend]
  end

  C -->|JSON/HTTP| CTRL[ProductController<br/>Adaptador Entrada Web]
  CTRL -->|DTO -> Dominio| APP[ProductService<br/>Caso de Uso]
  APP -->|Puerto| PORT[(ProductRepositoryPort)]
  PORT --> ADP[JpaProductRepositoryAdapter<br/>Adaptador Salida]
  ADP --> JPA[ProductJpaRepository<br/>Spring Data]
  JPA --> DB[(PostgreSQL<br/>products)]

  subgraph Infraestructura
    CTRL
    ADP
    JPA
    CFG[WiringConfig<br/>beans]
  end

  subgraph Nucleo
    APP
    DOM[Product<br/>Entidad de Dominio]
    PORT
  end

  CFG -. inyecta .-> APP
```

Secuencia de una petición Create:
```mermaid
sequenceDiagram
  autonumber
  participant Client
  participant Controller as ProductController
  participant Service as ProductService
  participant Port as ProductRepositoryPort
  participant Adapter as JpaProductRepositoryAdapter
  participant DB as PostgreSQL

  Client->>Controller: POST /api/v1/products (JSON)
  Controller->>Service: create(name, desc, sku, price)
  Service->>Port: save(Product)
  Port->>Adapter: save(Product)
  Adapter->>DB: INSERT INTO products ...
  DB-->>Adapter: OK
  Adapter-->>Service: Product
  Service-->>Controller: Product
  Controller-->>Client: 201 Created (JSON)
```

Notas:
- Usa <br/> para saltos de línea en etiquetas de nodos.
- Evita “\n” dentro de etiquetas; el parser lo rechaza.
- Para texto en aristas punteadas, usa el formato `A -. texto .-> B` con espacios.
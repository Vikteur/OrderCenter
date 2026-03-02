# Order Center

A multi-module Spring Boot application for order management, built with Clean Architecture (Ports & Adapters).

## Tech Stack

- Java 25, Spring Boot 4.0.3
- PostgreSQL 17
- OpenAPI (contract-first)
- Maven multi-module

## Module Structure

| Module | Purpose |
|---|---|
| `order-center-domain` | Entities, value objects, domain logic |
| `order-center-usecase` | Application use cases and port interfaces |
| `order-center-adapter` | REST controllers, JPA repositories, Spring config |

## Prerequisites

- Java 25
- Maven 3.9+
- Docker & Docker Compose

## Running

```bash
# Start PostgreSQL
docker compose up -d

# Run the application
mvn spring-boot:run -pl order-center-adapter
```

The API is available at `http://localhost:8080`.

## API Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/api/orders` | List all orders |
| `POST` | `/api/orders` | Create a new order |

See [`openapi.yaml`](openapi.yaml) for the full API specification.

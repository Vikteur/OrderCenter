# Project Context

## Purpose
Backend service for a clothing webshop, exposing REST endpoints to retrieve and create orders. API-first via a central OpenAPI contract.

## Domain
- **Order**: `id` (UUID), `name` (String), `description` (String)

## Tech Stack
- Java 21, Spring Boot 3.x, Maven multi-module
- PostgreSQL, Lombok, Testcontainers

## Architecture — Clean Architecture, 3 layers

| Module | Rule |
|---|---|
| `*-domain` | Pure Java. Entities, Factories, `Notification` validation. No Spring. |
| `*-usecase` | Plain Java. One `execute()` method. Returns `Notification` or domain type. |
| `*-adapter` | Spring lives here. Controllers, gateways, repository implementations, BeanConfig. |

**Key patterns:**
- Entities created via Factory → returns `Creation<T>` (value + `Notification`)
- Validation collects errors, never throws
- Repository interfaces in `-usecase`, implementations in `-adapter`

## Code Style
- Lombok: `@Getter`, `@Builder` — never `@Data` or `@Setter`
- Test names: `given*_when*_then*`, AssertJ, Object Mothers for test data

## Git
- Branches: `feature/<ticket-id>` from `main`
- Conventional commits: `feat:`, `fix:`, `refactor:`

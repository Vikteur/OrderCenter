# Spring Boot Order Center - Implementation Plan

## Project Overview
Simple Spring Boot REST API for managing customer orders. Supports retrieving all orders and creating a new order.

## Functional Requirements
1. Retrieve all existing orders
2. Create a new order

## Tech Stack
- Java 25, Spring Boot 4.x, Maven
- PostgreSQL (via Docker)
- JUnit 5 + Mockito, Testcontainers

## Infrastructure
- `docker-compose.yml` — runs a local PostgreSQL instance for development
- `docker-compose-test.yml` — used by Testcontainers for integration tests

## Data Model

### Order
```
id          UUID       - auto-generated
name        String     - required
description String     - required
```

## API

### GET /api/orders
Returns a list of all orders.

### POST /api/orders
Creates a new order.

```json
{
  "name": "Order 1",
  "description": "A new order"
}
```

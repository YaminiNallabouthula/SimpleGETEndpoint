# SimpleGETEndpoint

Spring Boot REST API for product lookup by SKU.
![CI](https://github.com/YaminiNallabouthula/SimpleGETEndpoint/actions/workflows/ci.yml/badge.svg)

## Features
- GET /api/v1/products/{sku}
- Caffeine caching with @Cacheable (10 min TTL)
- H2 in-memory database with JPA
- Global error handling with RFC 9457 ProblemDetail
- Input validation on path variables
- OpenAPI/Swagger docs at /swagger-ui.html

## Tech
Java 21, Spring Boot 3, Maven, H2, Caffeine, springdoc-openapi

## Run
mvn spring-boot:run
Then open http://localhost:8080/swagger-ui.html

## Run with Docker
```bash
docker build -t simple-get-endpoint .
docker run -p 8080:8080 simple-get-endpoint
```
Then open http://localhost:8080/swagger-ui.html

## Example
GET /api/v1/products/SKU-123

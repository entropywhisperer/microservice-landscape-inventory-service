# Inventory Service - Microservice Landscape

A Spring Boot-based microservice responsible for inventory management in a distributed e-commerce system. This service handles stock availability checks based on product SKU codes and requested quantities.

## Architecture Context
This service is part of a project demonstrating scalable microservice architecture patterns, clean code practices, and domain-driven design principles.

## Features
- **Inventory Management:** Check stock availability for products
- **Observability:** Comprehensive logging and metrics
- **API Documentation:** Auto-generated OpenAPI 3.1 specification (development profile)
- **Code Quality:** Automated code formatting with Spotless
- **Container Ready:** Full Docker and Kubernetes support

## Tech Stack
- **Java 21**
- **Spring Boot 4.0.0**
- **PostgreSQL 18.x** (persistence)
- **Maven 3.9+** (wrapper included)
- **SpringDoc OpenAPI 3.x**
- **Testcontainers 2.x** (integration testing)
- **Spotless** with Google Java Format 1.33.0
- **Spring Boot Actuator** (metrics and health checks)
- **Prometheus** (metrics collection)
- **Loki** (log aggregation)

## Prerequisites
- Java 21
- PostgreSQL 18.x running locally
- Docker (optional, for containerized runs)

## Local Development
### Environment Setup
Set the required environment variables (example):
```bash
export DATASOURCE_URL=jdbc:postgresql://localhost:5432/inventory_service
export DB_USERNAME=postgres
export DB_PASSWORD=postgres
export LOKI_URI=localhost:3100
export SPRING_PROFILES_ACTIVE=dev
```

### Running the Service
Using Maven Wrapper:
```bash
./mvnw spring-boot:run
```

Building a Docker image:
```bash
./mvnw spring-boot:build-image
```

### Kubernetes Deployment (Recommended)
For a complete local development environment with all dependencies, use the Kubernetes manifests from the [k8s-infra](https://github.com/entropywhisperer/microservice-landscape-k8s-infra) repository.

## API Documentation
When running with the `dev` profile active, access the OpenAPI documentation at:
- Swagger UI: `/openapi/swagger-ui.html`
- OpenAPI spec: `/openapi/v3/api-docs`

## Testing
Run tests using the Maven wrapper:
```bash
./mvnw verify            # Unit & Integration tests (requires Testcontainers)
```

## Build & CI
The project uses GitHub Actions for continuous integration. The workflow (`.github/ci-pipeline.yml`) includes:
- Code compilation
- Unit and integration tests
- Code formatting verification with Spotless
- Building package (fat-JAR)

## Deployment
This service is designed to be deployed as part of a Kubernetes ecosystem. See the [k8s-infra](https://github.com/entropywhisperer/microservice-landscape-k8s-infra) repository for deployment manifests and overlays for different environments.


## Pre-commit Hook
To automatically format code before committing, add this pre-commit hook to ``.git/hooks/pre-commit:``

```bash
#!/bin/sh
./mvnw spotless:apply
git add -u
```

## License

Licensed under the **MIT License**. See the [`LICENSE`](LICENSE) file for details.


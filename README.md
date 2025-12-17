# Inventory Service - Microservice Landscape

## Overview
Inventory Service is a core component of a microservice landscape, responsible for managing all inventory-related functionality.

## Architecture Context
This service is part of a project demonstrating scalable microservice architecture patterns, clean code practices, and domain-driven design principles.

## Tech Stack
- **Framework:** Spring Boot 4.0.0
- **Database:** PostgreSQL 18.1
- **API Documentation:** SpringDoc OpenAPI 3.0.0
- **Code Formatting:** Spotless with Google Java Format 1.33.0
- **Build Tool:** Maven 3.9+
- **Java Version:** 21+
- **Containerization:** Docker

## Features
- **Inventory Management:** CRUD operations for inventory
- **RESTful API:** Fully documented endpoints following REST conventions
- **Code Quality:** Consistent code formatting with Spotless
- **Validation:** Comprehensive input validation and error handling
- **Pagination & Filtering:** Efficient data retrieval for large catalogs

## API Documentation
Once the service is running, access the API documentation at:

- **Swagger UI:** /openapi/swagger-ui.html
- **OpenAPI JSON:** /openapi/v3/api-docs

## Code Formatting

This project uses Spotless with Google Java Format to maintain consistent code style. The build will fail if code doesn't meet formatting standards.

## Formatting Commands

```bash
# Check formatting without applying changes
mvn spotless:check

# Apply formatting to fix violations
mvn spotless:apply
```

## Pre-commit Hook
To automatically format code before committing, add this pre-commit hook to ``.git/hooks/pre-commit:``

```bash
#!/bin/sh
./mvnw spotless:apply
git add -u
```


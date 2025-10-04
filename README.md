# Quick Health Hub Backend

Production-ready Java backend for Quick Health Hub frontend.

## Requirements
- Java 21
- Maven
- Docker (for containerization)
- PostgreSQL (for production)

## Environment Variables
- SPRING_PROFILES_ACTIVE (dev/prod)
- DATABASE_URL or SPRING_DATASOURCE_URL
- SPRING_DATASOURCE_USERNAME
- SPRING_DATASOURCE_PASSWORD
- JWT_SECRET
- JWT_EXPIRATION_SECONDS

## Run Locally (Dev)
```
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## Run Tests
```
mvn test
```

## Build Docker Image
```
docker build -t quickhealthhub-backend .
```

## Run with Docker Compose
```
docker-compose up
```

## API Docs
OpenAPI UI: http://localhost:8080/swagger-ui.html

## Database Migrations
Flyway runs automatically. Initial admin user is created (see V1__init.sql). Change password after first run.

## Integration Tests
Testcontainers used for Postgres integration tests.

## Contact
See openapi.yaml for full API contract.


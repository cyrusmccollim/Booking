# Booking

REST API for booking concert seats. Spring Boot 4, Java 21, MySQL.

## Requirements

- Java 21
- Docker

## Run

```
./mvnw spring-boot:run
```

MySQL starts from `compose.yaml`. The API is on port 8080.

## Test

```
./mvnw test
```

Tests run against a MySQL container.

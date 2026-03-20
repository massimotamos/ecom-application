# E-commerce Microservices

This repository now runs as three Spring Boot services instead of a single monolith:

- `product-service` on port `8081`
- `user-service` on port `8082`
- `order-service` on port `8083`

`order-service` owns carts and orders. It validates users through `user-service` and fetches product data from `product-service` over HTTP.

## Build

```powershell
./mvnw clean package
```

## Run locally

Start PostgreSQL databases:

```powershell
docker compose up -d postgres
```

Run each service from its module:

```powershell
./mvnw -pl product-service spring-boot:run
./mvnw -pl user-service spring-boot:run
./mvnw -pl order-service spring-boot:run
```

## Run with Docker Compose

```powershell
docker compose up --build
```

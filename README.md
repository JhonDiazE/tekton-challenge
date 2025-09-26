# TEKTON Challenge 

## Requirements
- Java 21
- Maven
- Docker & Docker Compose

## Run with docker-compose (recommend)
1. Build jar:
   mvn clean package -DskipTests

2. Start containers:
   docker-compose up --build

API: http://localhost:8080

Swagger UI: http://localhost:8080/swagger-ui/index.html

Endpoints:
- GET /api/calc/sum?num1=10&num2=5
- GET /api/calc/history?page=0&size=20

## Config
- application.yml uses DB at jdbc:postgresql://localhost:5432/percentdb
- docker-compose sets DB host to `db` for containerized run.

## Tests
mvn test

## Notes
- The external percentage service is a mock (`MockPercentageClient`). Configure via env:
    - MOCK_PERCENTAGE_VALUE (e.g. 0.15)
    - MOCK_PERCENTAGE_FAIL (true/false)

- Cache stores percentage for 30 minutes. If external service fails, the last cached value is used. If no cached value present, the API returns 500 error.


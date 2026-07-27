# Payment Risk API

A personal Java/Spring Boot project demonstrating backend engineering skills relevant to fintech: REST APIs, payment processing, basic risk screening, PostgreSQL persistence, Spring Security, validation, Maven and unit testing.

## Tech stack
- Java 17
- Spring Boot 3
- Spring Web / REST
- Spring Data JPA
- PostgreSQL
- Spring Security (HTTP Basic)
- Maven
- JUnit 5
- Docker Compose

## Features
- Create payment transactions through a REST API
- Validate customer ID, amount and ISO-style 3-letter currency codes
- Apply a simple deterministic risk rule:
  - <= 1,000: LOW
  - > 1,000 and <= 5,000: MONITOR
  - > 5,000: REVIEW and hold the payment
- Store payments in PostgreSQL
- Retrieve the 20 most recent payments
- Protect API endpoints with Spring Security
- Unit tests for risk decisions

## Run locally
1. Install Java 17 and Maven.
2. Start PostgreSQL:
   `docker compose up -d`
3. Run:
   `mvn spring-boot:run`
4. Use Basic Auth: `admin / admin123`

## Example request
POST `/api/payments`

```json
{
  "customerId": "CUST-1001",
  "amount": 1250.00,
  "currency": "GBP"
}
```

Expected result includes `status: ACCEPTED` and `riskDecision: MONITOR`.

## GitHub portfolio note
This is a learning/personal project. The risk rules are intentionally simplified and are not suitable for real financial decision-making.

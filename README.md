# Seller Fee & Order Processing Platform

Spring Boot REST API for seller accounts, fee rules, fee estimates, and order processing. This repository was reset from the previous dashboard as requested.

## Stack
- Java 21, Spring Boot 3.4, Spring Web, Spring Data JPA, Bean Validation
- PostgreSQL in production; H2 for local development/tests
- Maven

## Run
```bash
mvn spring-boot:run
```
H2 console: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:sellerfees`).

## API
- `POST /api/sellers` create seller
- `GET /api/sellers` list sellers
- `POST /api/fee-rules` create fee rule
- `GET /api/fee-rules` list fee rules
- `POST /api/orders` create and calculate order fees
- `GET /api/orders/{id}` retrieve order
- `GET /api/orders` list orders

Order fee = item subtotal × percentage + fixed fee per order. Rule selection uses seller + category, falling back to seller's `DEFAULT` rule. Amounts use `BigDecimal`; invalid requests return structured 400 responses. This is an MVP foundation; authentication, migrations, idempotency, and payment-provider integration are follow-up production hardening.

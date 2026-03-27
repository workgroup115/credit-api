# credit-api

A RESTful API for credit and loan management built with Spring Boot 3.5, Java 21, and PostgreSQL.

Built as part of a Java refresh project to demonstrate backend development skills in a fintech context.

---

## Tech Stack

- **Java 21**
- **Spring Boot 3.5**
- **Spring Data JPA / Hibernate**
- **Spring Security 6**
- **PostgreSQL**
- **Lombok**
- **Maven**

---

## Architecture

The project follows a layered architecture with clear separation of concerns:

```
controller/     → REST endpoints, HTTP request/response handling
service/        → Business logic, entity-to-DTO mapping
repository/     → Spring Data JPA interfaces
entity/         → JPA entities (Customer, LoanApplication)
dto/            → Request and response records
exception/      → Custom exceptions and global exception handler
config/         → Security configuration
```

---

## Data Model

```
Customer 1 ──── * LoanApplication
```

**Customer**
- id, name, email, country, balance, createdAt

**LoanApplication**
- id, amount, purpose, status (PENDING / APPROVED / REJECTED), createdAt, updatedAt
- customer_id (foreign key → customers)

---

## Endpoints

### Customers

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/customers` | Create a new customer |
| GET | `/customers` | List all customers |
| GET | `/customers/{id}` | Get customer by ID |

### Loans

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/loans` | Submit a loan application |
| GET | `/loans` | List all loan applications |
| GET | `/loans/{id}` | Get loan by ID |
| PATCH | `/loans/{id}/status?status=APPROVED` | Update loan status |

---

## Running Locally

### Prerequisites
- Java 21
- PostgreSQL
- Maven

### 1. Create the database

```sql
CREATE DATABASE creditapi;
```

### 2. Configure application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/creditapi
spring.datasource.username=postgres
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Run the application

```bash
./mvnw spring-boot:run
```

Hibernate will create the tables automatically on first run.

---

## Design Decisions

**Records for DTOs** — Java 16+ records are used for all request and response objects, eliminating boilerplate while keeping immutability.

**N+1 prevention** — The `GET /loans` endpoint uses a JPQL `JOIN FETCH` query to load loans and their associated customers in a single database query, avoiding the N+1 problem inherent in lazy loading.

**Centralized exception handling** — A `@RestControllerAdvice` global handler intercepts all exceptions and returns consistent JSON error responses across all endpoints:

```json
{
  "status": 404,
  "message": "Customer not found with id: 999",
  "timestamp": "2026-03-06T16:00:00"
}
```

**FetchType.LAZY** — The `@ManyToOne` relationship between `LoanApplication` and `Customer` uses lazy loading to avoid unnecessary queries when customer data is not needed.

---

## Example Requests

**Create a customer:**
```http
POST /customers
Content-Type: application/json

{
  "name": "Alice",
  "email": "alice@example.com",
  "country": "US",
  "balance": 1500.0
}
```

**Submit a loan application:**
```http
POST /loans
Content-Type: application/json

{
  "customerId": 1,
  "amount": 5000.0,
  "purpose": "Home renovation"
}
```

**Approve a loan:**
```http
PATCH /loans/1/status?status=APPROVED
```

---

## Author

Henry Molina — [workgroup115@gmail.com](mailto:workgroup115@gmail.com)
# Smart Expense Sharing System - Spring Boot Migration

This project is the Spring Boot REST API migration of the uploaded JDBC project.

## Stack
- Java 18 (matches the original Maven configuration and the current Spring Boot setup)
- Spring Boot 4.1.1
- Spring Web
- Spring Data JPA / Hibernate
- MySQL
- Maven

## Database
The application uses the existing `expense_tracker` database and maps to the existing tables. `ddl-auto=none` is intentional so Hibernate does not alter the existing schema.

Set the MySQL password before running. Either edit `src/main/resources/application.properties` or set the `DB_PASSWORD` environment variable.

Default URL: `jdbc:mysql://localhost:3306/expense_tracker`
Default username: `root`
Server port: `8081`

## Main API endpoints
### Users
- GET `/users`
- GET `/users/{id}`
- POST `/users`
- PUT `/users/{id}`
- DELETE `/users/{id}`

### Expenses
- GET `/expenses`
- GET `/expenses/{id}`
- POST `/expenses`
- PUT `/expenses/{id}`
- DELETE `/expenses/{id}`
- POST `/expenses/split/equal`
- POST `/expenses/split/exact`
- POST `/expenses/split/percentage`
- GET `/expenses/{id}/splits`
- GET `/expenses/balances`

### Transactions
- GET `/transactions`
- GET `/transactions/{id}`
- POST `/transactions`

## Example user request
POST `/users`
```json
{
  "name": "Alice",
  "email": "alice@example.com",
  "phone": "9999999999"
}
```

## Example equal split
POST `/expenses/split/equal`
```json
{
  "paidBy": 1,
  "amount": 1000,
  "description": "Dinner",
  "participants": [1, 2, 3]
}
```

The migration intentionally keeps the original split behavior: each participant receives an equal two-decimal share using HALF_UP rounding. Existing JDBC DAO/DBConnection/console-menu code is replaced by Spring Data repositories, services, and REST controllers.

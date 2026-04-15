# Warehouse Management API

This project is a simple RESTful API for managing a shop warehouse inventory. It was built using Java 21 and Spring Boot 3 as part of a technical assessment.

## How to Run

1. Clone the repository

```bash
git clone https://github.com/Spectrevuln-sketch/test_geli_whm
cd warehouse_management
```

2. Run the application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

---

## Tech Stack

* Java 21
* Spring Boot 3
* Spring Data JPA (Hibernate)
* H2 in-memory database

---

## Design Decisions

The application uses a layered architecture:
Controller → Service → Repository → Database

The goal is to separate concerns so that each layer has a clear responsibility.

DTOs are grouped per endpoint using a nested class approach. Each feature has its own request and response structure in a single class, which makes it easier to read and maintain.

Constructor-based dependency injection is used instead of Lombok to keep things explicit and simple.

Business logic is placed in the service layer. For example, stock validation is handled when processing a purchase to prevent negative inventory.

Exception handling is centralized using a custom BusinessException and a handler to ensure consistent API responses.

---

## Database

This project uses H2 in-memory database for simplicity and ease of setup.

No external database configuration is required. The data will be reset every time the application restarts.

In a real-world scenario, this can be replaced with PostgreSQL or MySQL.

---

## Assumptions

* The system manages a single warehouse
* Stock is handled at the variant level
* No authentication or authorization is included
* Concurrency is handled in a basic way using optimistic locking

---

## API Endpoints

Create Item
POST /items

Request:

```json
{
  "name": "T-Shirt",
  "description": "Cotton"
}
```

---

Get Items
GET /items

---

Create Variant
POST /items/{itemId}/variants

Request:

```json
{
  "name": "Red - L",
  "price": 100000,
  "stock": 10
}
```

---

Purchase Item
POST /purchase

Request:

```json
{
  "variantId": 1,
  "quantity": 2
}
```

---

Error Example:

```json
{
  "code": "400",
  "message": "Stock not enough",
  "data": null
}
```

---

## Notes

This project focuses on clarity and maintainability rather than adding unnecessary complexity.

The main goal was to implement the required features while keeping the code clean and easy to understand.

# Appointment Booking API

A Spring Boot REST API for booking appointments. This project is designed for a freelancing portfolio and fits businesses like salons, clinics, tutors, consultants, and service providers.

## Features

- Customer registration
- Service catalog management
- Appointment booking
- Prevents double booking for the same service at the same time
- View all appointments
- Filter appointments by date
- Update appointment status
- Cancel appointments
- DTO-based request and response models
- Validation with field-level errors
- Global exception handling
- MySQL configuration through environment variables
- Swagger/OpenAPI documentation
- H2 test configuration

## Tech Stack

- Java 17
- Spring Boot 4
- Spring Web
- Spring Data JPA
- Spring Validation
- MySQL
- H2 for tests
- Lombok
- Springdoc OpenAPI
- Maven

## Database Setup

```sql
CREATE DATABASE appointment_booking;
```

## Environment Variables

| Variable | Example |
| --- | --- |
| `DB_URL` | `jdbc:mysql://localhost:3306/appointment_booking` |
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | `password` |
| `SERVER_PORT` | `8082` |

## Run Application

```bash
export DB_URL=jdbc:mysql://localhost:3306/appointment_booking
export DB_USERNAME=root
export DB_PASSWORD=your_password
./mvnw spring-boot:run
```

Base URL:

```text
http://localhost:8082
```

Swagger UI:

```text
http://localhost:8082/swagger-ui.html
```

## Run Tests

```bash
./mvnw test
```

Tests use H2, so they do not need your local MySQL credentials.

## Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/customers` | Create customer |
| `GET` | `/api/customers` | Get all customers |
| `POST` | `/api/services` | Create service |
| `GET` | `/api/services` | Get all services |
| `POST` | `/api/appointments` | Book appointment |
| `GET` | `/api/appointments` | Get all appointments |
| `GET` | `/api/appointments/date?date=2026-04-20` | Get appointments by date |
| `GET` | `/api/appointments/{id}` | Get appointment by ID |
| `PATCH` | `/api/appointments/{id}/status` | Update appointment status |
| `DELETE` | `/api/appointments/{id}` | Cancel appointment |

## Create Customer

```bash
curl -X POST http://localhost:8082/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "John Doe",
    "email": "john@example.com",
    "phone": "+91-9876543210"
  }'
```

## Create Service

```bash
curl -X POST http://localhost:8082/api/services \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Haircut",
    "description": "Basic haircut and styling",
    "durationMinutes": 45,
    "price": 499.00
  }'
```

## Book Appointment

```bash
curl -X POST http://localhost:8082/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "CUSTOMER_UUID",
    "serviceId": "SERVICE_UUID",
    "appointmentTime": "2026-04-20T11:30:00",
    "notes": "First visit"
  }'
```

## Portfolio Description

Spring Boot Appointment Booking REST API with customers, services, appointment scheduling, date filtering, conflict prevention, validation, exception handling, MySQL, and Swagger documentation.

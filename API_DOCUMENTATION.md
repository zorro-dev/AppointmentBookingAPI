# Appointment Booking API Documentation

**Base URL:** `http://localhost:8082`  
**Content-Type:** `application/json`  
**Swagger UI:** `http://localhost:8082/swagger-ui.html`

## Create Customer

**`POST /api/customers`**

```json
{
  "fullName": "John Doe",
  "email": "john@example.com",
  "phone": "+91-9876543210"
}
```

## Get Customers

**`GET /api/customers`**

## Create Service

**`POST /api/services`**

```json
{
  "name": "Haircut",
  "description": "Basic haircut and styling",
  "durationMinutes": 45,
  "price": 499.00
}
```

## Get Services

**`GET /api/services`**

## Book Appointment

**`POST /api/appointments`**

```json
{
  "customerId": "CUSTOMER_UUID",
  "serviceId": "SERVICE_UUID",
  "appointmentTime": "2026-04-20T11:30:00",
  "notes": "First visit"
}
```

Response:

```json
{
  "id": "APPOINTMENT_UUID",
  "customerId": "CUSTOMER_UUID",
  "customerName": "John Doe",
  "customerEmail": "john@example.com",
  "serviceId": "SERVICE_UUID",
  "serviceName": "Haircut",
  "durationMinutes": 45,
  "price": 499.00,
  "appointmentTime": "2026-04-20T11:30:00",
  "status": "BOOKED",
  "notes": "First visit",
  "createdAt": "2026-04-14T12:00:00",
  "updatedAt": "2026-04-14T12:00:00"
}
```

## Get Appointments

**`GET /api/appointments`**

## Get Appointments By Date

**`GET /api/appointments/date?date=2026-04-20`**

## Get Appointment By ID

**`GET /api/appointments/{id}`**

## Update Appointment Status

**`PATCH /api/appointments/{id}/status`**

```json
{
  "status": "COMPLETED"
}
```

Allowed values:

```text
BOOKED, COMPLETED, CANCELLED
```

## Cancel Appointment

**`DELETE /api/appointments/{id}`**

Response:

```text
Appointment cancelled successfully
```

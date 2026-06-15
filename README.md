# Event-Driven Order Processing System

## Overview

A distributed microservices application that processes customer orders asynchronously using Apache Kafka. The system simulates a real-world e-commerce workflow where orders pass through inventory, payment, and notification services.

Users can create orders through a web interface and monitor their progress as events are processed across multiple services.

---

## Architecture

```text
User Interface
      |
      v
Order Service (8091)
      |
      v
Kafka Topic: order.created
      |
      v
Inventory Service (8092)
      |
      v
Kafka Topic: inventory.reserved
      |
      v
Payment Service (8093)
      |
      v
Kafka Topic: payment.completed
      |
      v
Notification Service (8094)
```

---

## Features

- Create orders from a browser-based UI
- View all orders stored in PostgreSQL
- Event-driven communication using Kafka
- Asynchronous order processing
- Order status tracking
- Dockerized multi-service deployment
- Independent microservice architecture

---

## Tech Stack

### Backend

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Kafka
- Maven

### Database

- PostgreSQL

### Infrastructure

- Apache Kafka
- Docker
- Docker Compose

---

## Services

### Order Service

Responsibilities:

- Create orders
- Store orders in PostgreSQL
- Publish order events
- Display the web UI

Port:

```text
8091
```

---

### Inventory Service

Responsibilities:

- Consume order events
- Reserve inventory
- Publish inventory events

Port:

```text
8092
```

---

### Payment Service

Responsibilities:

- Consume inventory events
- Process payments
- Publish payment events

Port:

```text
8093
```

---

### Notification Service

Responsibilities:

- Consume payment events
- Notify customers

Port:

```text
8094
```

---

## Event Flow

```text
ORDER_CREATED
        ↓
INVENTORY_RESERVED
        ↓
PAYMENT_COMPLETED
        ↓
NOTIFICATION_SENT
```

---

## Running the Project

### Start everything

```bash
docker compose up --build
```

Open:

```text
http://localhost:8091
```

---

## API

### Create Order

```http
POST /api/orders
```

Request:

```json
{
  "customerEmail": "test@example.com",
  "productId": "IPHONE-15",
  "quantity": 1,
  "amount": 999.99
}
```

### Get All Orders

```http
GET /api/orders
```

---

## Future Improvements

- Add authentication
- Add Redis caching
- Add Prometheus monitoring
- Add Grafana dashboards
- Add Kubernetes deployment
- Add CI/CD pipeline

---

## Author

Yaksh Shah

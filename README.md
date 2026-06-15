# Event-Driven Order Processing System

A microservices-based order processing system that uses event-driven communication to process orders across inventory, payment, and notification services.

## What It Does

Users can create orders through a web UI. Once an order is created, the system publishes events through Kafka and processes the order asynchronously across multiple services.

## Architecture

Order Service → Kafka → Inventory Service → Kafka → Payment Service → Kafka → Notification Service

## Services

- **Order Service**: Creates orders, stores them in PostgreSQL, publishes order events, and displays the web UI.
- **Inventory Service**: Consumes order events and publishes inventory reservation events.
- **Payment Service**: Consumes inventory events and publishes payment completion events.
- **Notification Service**: Consumes payment events and logs customer notifications.

## Features

- Create orders from a browser-based UI
- View all created orders
- PostgreSQL-backed order persistence
- Kafka-based asynchronous event processing
- Order status tracking
- Dockerized multi-service deployment

## Tech Stack

- Java 17
- Spring Boot
- Apache Kafka
- PostgreSQL
- Docker
- Maven

## Run Locally

```bash
docker compose up --build

Open:

http://localhost:8091
API Endpoint

Create order:

POST /api/orders

Example request:

{
  "customerEmail": "test@example.com",
  "productId": "IPHONE-15",
  "quantity": 1,
  "amount": 999.99
}
Event Flow
ORDER_CREATED
   ↓
INVENTORY_RESERVED
   ↓
PAYMENT_COMPLETED
   ↓
NOTIFICATION_SENT
Developer

Yaksh Shah
```

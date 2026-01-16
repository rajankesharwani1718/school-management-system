# School Management System - Microservices Architecture

## Technology Stack
- Java 21 (Java 25 not yet released, using latest stable)
- Spring Boot 3.2.x
- PostgreSQL
- Apache Kafka
- React.js
- Docker & Docker Compose

## Microservices

1. **config-server** (Port: 8888) - Centralized configuration
2. **api-gateway** (Port: 8080) - API Gateway with routing
3. **auth-service** (Port: 8081) - Authentication & Authorization
4. **employee-service** (Port: 8082) - Employee management
5. **student-service** (Port: 8083) - Student management
6. **admission-service** (Port: 8084) - Admission management
7. **exam-service** (Port: 8085) - Exam management
8. **library-service** (Port: 8086) - Library management
9. **inventory-service** (Port: 8087) - Inventory management
10. **notification-service** (Port: 8088) - Notification management
11. **attendance-service** (Port: 8089) - Attendance management

## Getting Started

### Prerequisites
- Java 21
- Maven 3.8+
- Docker & Docker Compose
- Node.js 18+ (for React UI)

### Running the Services

1. Start infrastructure (PostgreSQL, Kafka):
```bash
docker-compose up -d
```

2. Start Config Server first:
```bash
cd config-server && mvn spring-boot:run
```

3. Start other services in any order
4. Start React UI:
```bash
cd ui && npm install && npm start
```

## Architecture Overview

```
[React UI] → [API Gateway] → [Microservices]
                ↓
         [Auth Service]
                ↓
         [Config Server]
                ↓
            [Kafka]
```

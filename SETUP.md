# School Management System - Setup Guide

## Prerequisites

1. **Java 21** - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
2. **Maven 3.8+** - Download from [Apache Maven](https://maven.apache.org/download.cgi)
3. **Docker & Docker Compose** - For PostgreSQL and Kafka
4. **Node.js 18+** - For React UI

## Step 1: Start Infrastructure

Start PostgreSQL and Kafka using Docker Compose:

```bash
docker-compose up -d
```

Wait for services to be ready (about 30 seconds).

## Step 2: Build All Services

From the root directory:

```bash
mvn clean install
```

## Step 3: Start Services

### Start Config Server First (Required)

```bash
cd config-server
mvn spring-boot:run
```

Wait until you see "Started ConfigServerApplication" in the logs.

### Start API Gateway (in a new terminal)

```bash
cd api-gateway
mvn spring-boot:run
```

### Start All Microservices (each in a new terminal)

```bash
# Auth Service
cd auth-service && mvn spring-boot:run

# Employee Service
cd employee-service && mvn spring-boot:run

# Student Service
cd student-service && mvn spring-boot:run

# Admission Service
cd admission-service && mvn spring-boot:run

# Exam Service
cd exam-service && mvn spring-boot:run

# Library Service
cd library-service && mvn spring-boot:run

# Inventory Service
cd inventory-service && mvn spring-boot:run

# Notification Service
cd notification-service && mvn spring-boot:run

# Attendance Service
cd attendance-service && mvn spring-boot:run
```

## Step 4: Start React UI

```bash
cd ui
npm install
npm start
```

The UI will open at http://localhost:3000

## Step 5: Test the System

### Register a User

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123",
    "email": "admin@school.com",
    "role": "ADMIN"
  }'
```

### Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

### Create a Student

```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "phone": "1234567890",
    "dateOfBirth": "2010-01-01",
    "className": "10A",
    "rollNumber": "001"
  }'
```

## Service Ports

- Config Server: 8888
- API Gateway: 8080
- Auth Service: 8081
- Employee Service: 8082
- Student Service: 8083
- Admission Service: 8084
- Exam Service: 8085
- Library Service: 8086
- Inventory Service: 8087
- Notification Service: 8088
- Attendance Service: 8089
- React UI: 3000

## Troubleshooting

### Port Already in Use

If a port is already in use, change it in the service's `application.yml` file.

### Database Connection Issues

Ensure PostgreSQL is running:
```bash
docker ps
```

Check logs:
```bash
docker logs <container-id>
```

### Kafka Issues

Restart Kafka:
```bash
docker-compose restart kafka
```

## Stopping Services

Stop all Docker services:
```bash
docker-compose down
```

Stop Spring Boot services: Press `Ctrl+C` in each terminal.

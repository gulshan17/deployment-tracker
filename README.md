# Deployment Tracker

A Spring Boot REST API for tracking deployment records and calculating deployment metrics.

## Features

- Retrieve all deployments
- Retrieve a deployment by ID
- Filter deployments by service
- Filter deployments by status
- Filter deployments by both service and status
- Deployment metrics endpoint
- Global exception handling
- In-memory H2 database
- Seeded sample data
- Unit and controller tests

---

## Tech Stack

- Java 21
- Spring Boot 4
- Spring MVC
- Hibernate / JPA
- H2 Database
- Maven
- JUnit 5
- Mockito

---

## Project Structure

```text
src/main/java/com/gulshan17/deployment_tracker

├── controller
│   └── DeploymentController
│
├── dao
│   ├── DeploymentDAO
│   └── DeploymentDAOImpl
│
├── entity
│   ├── Deployment
│   └── DeploymentMetrics
│
├── exception
│   ├── DeploymentNotFoundException
│   └── GlobalExceptionHandler
│
├── service
│   └── DeploymentService
│
└── DeploymentTrackerApplication
```

---

## Prerequisites

- Java 21 or later (`java -version` to verify)
- No Maven installation needed — the project uses the Maven wrapper (`./mvnw`, or `mvnw.cmd` on Windows)

---

## Running the Application

### Clone the Repository

```bash
git clone <repository-url>
cd deployment-tracker
```

### Start the Application

```bash
./mvnw spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

---

## Running Tests

Run all tests:

```bash
./mvnw test
```

---

## H2 Database Console

H2 Console is enabled for development.

URL:

```text
http://localhost:8080/h2-console
```

Connection Details:

```text
JDBC URL : jdbc:h2:mem:deploymentdb
Username : user
Password : password
```

---

## API Endpoints

### Get All Deployments

```http
GET /deployments
```

Example:

```http
GET /deployments
```

---

### Get Deployment By ID

```http
GET /deployments/{id}
```

Example:

```http
GET /deployments/deploy_001
```

---

### Filter By Service

```http
GET /deployments?service=billing-api
```

---

### Filter By Status

```http
GET /deployments?status=FAILED
```

---

### Filter By Service And Status

```http
GET /deployments?service=billing-api&status=FAILED
```

---

### Deployment Metrics

```http
GET /deployments/metrics
```

Sample Response:

```json
{
  "totalDeployments": 30,
  "successRate": 66.67,
  "averageDuration": 204.43,
  "p95Duration": 450
}
```

---

## Error Handling

When a deployment cannot be found:

Request:

```http
GET /deployments/deploy_999
```

Response:

```http
404 Not Found
```

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Deployment not found: deploy_999",
  "timestamp": "2026-06-11T10:15:30Z"
}
```

---

## Author

Gulshan Kumar
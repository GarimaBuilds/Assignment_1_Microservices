# Assignment 1 — Microservices Practical / Hands-on

This submission contains complete solutions for both questions in the supplied assignment.

## Question 1 — Service-to-Service REST Communication

### Services
- Customer Service — port `8081`
- Payment Service — port `8082`

Payment Service uses Spring `RestClient` to call Customer Service.

### Endpoints
Customer Service:
`GET http://localhost:8081/api/customers/C101`

Expected:
```json
{
  "customerId": "C101",
  "name": "Rahul",
  "status": "ACTIVE"
}
```

Payment Service:
`GET http://localhost:8082/api/payments/validate/C101`

Expected:
```text
Customer C101 is eligible for payment
```

### Run
Start Customer Service first:
```text
cd customer-service
mvn spring-boot:run
```

In another terminal:
```text
cd payment-service
mvn spring-boot:run
```

Then test:
```text
http://localhost:8081/api/customers/C101
http://localhost:8082/api/payments/validate/C101
```

---

## Question 2 — API Gateway Routing

### Services
- Student Service — port `8081`
- Course Service — port `8082`
- API Gateway — port `8080`

The API Gateway uses Spring Cloud Gateway Server Web MVC and routes requests by path.

### Routes

| Gateway path | Destination |
|---|---|
| `/api/students/**` | `http://localhost:8081` |
| `/api/courses/**` | `http://localhost:8082` |

### Student endpoint

`GET http://localhost:8080/api/students/S101`

Expected:
```json
{
  "studentId": "S101",
  "name": "Amit",
  "course": "Java Full Stack"
}
```

### Course endpoint

`GET http://localhost:8080/api/courses/C101`

Expected:
```json
{
  "courseId": "C101",
  "courseName": "Java Full Stack",
  "duration": "6 Months"
}
```

### Run

Start Student Service:
```text
cd student-service
mvn spring-boot:run
```

Start Course Service in another terminal:
```text
cd course-service
mvn spring-boot:run
```

Start API Gateway in another terminal:
```text
cd api-gateway
mvn spring-boot:run
```

Test through the gateway:
```text
http://localhost:8080/api/students/S101
http://localhost:8080/api/courses/C101
```

The gateway is the single entry point for Question 2. Business logic remains inside Student and Course services.

## Requirements

The projects use:
- Java 21
- Spring Boot 3.5.4
- Spring Cloud 2025.0.0 for the Gateway
- Maven


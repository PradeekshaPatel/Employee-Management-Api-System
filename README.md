# Employee Management REST API

RESTful CRUD API to manage employee records, built with **Java**, **Spring Boot**, **Spring Data JPA**, and **MySQL**.

## Features

- Create, read, update, and delete employee records
- Spring Data JPA persistence with Jakarta Persistence annotations
- Global exception handling using `@ControllerAdvice`
- Input validation on employee fields
- Integration tests for all CRUD endpoints

## Tech Stack

- Java 17
- Spring Boot 3.2
- Spring Web
- Spring Data JPA
- MySQL
- Gradle

## Prerequisites

- Java 17+ (Java 17 or newer required for Spring Boot 3)
- MySQL 8+
- Gradle (or use the included wrapper)

> **Note:** If `JAVA_HOME` points to Java 8, set it to Java 17+ before building:
> `set JAVA_HOME=C:\Program Files\Java\jdk-26.0.1` (Windows)

## Database Setup

Create the database in MySQL:

```sql
CREATE DATABASE employee_db;
```

Update credentials in `src/main/resources/application.properties` if needed:

```properties
spring.datasource.username=root
spring.datasource.password=password
```

## Run the Application

```bash
./gradlew bootRun
```

On Windows:

```bash
gradlew.bat bootRun
```

The API starts at `http://localhost:8080`.

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/employees` | Create a new employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee by ID |
| DELETE | `/api/employees/{id}` | Delete employee by ID |

## Sample Request (POST)

```json
{
  "name": "Pradeeksha Patel",
  "email": "pradeek@example.com",
  "department": "Engineering",
  "jobTitle": "Backend Developer"
}
```

## Error Response (Invalid ID)

```json
{
  "timestamp": "2026-07-06T12:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Employee not found with id: 999"
}
```

## Run Tests

```bash
./gradlew test
```

Tests use an in-memory H2 database.

## Postman Testing

Import the endpoints above into Postman and test:

1. **POST** `/api/employees` with a JSON body
2. **GET** `/api/employees` to list all records
3. **GET** `/api/employees/1` to fetch by ID
4. **PUT** `/api/employees/1` to update a record
5. **DELETE** `/api/employees/1` to remove a record
6. **GET** `/api/employees/999` to verify the 404 error handler

## Project Structure

```
src/main/java/com/pradeeksha/employeemanagement/
├── EmployeeManagementApplication.java
├── controller/
│   └── EmployeeController.java
├── model/
│   └── Employee.java
├── repository/
│   └── EmployeeRepository.java
└── exception/
    ├── EmployeeNotFoundException.java
    ├── ErrorResponse.java
    └── GlobalExceptionHandler.java
```

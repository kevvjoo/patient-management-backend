# Patient Management Backend

A RESTful CRUD application for patient management built with Spring Boot 3.3.5 and Java 21.

## 🎯 Overview

This application provides a backend service for managing patient records with full CRUD (Create, Read, Update, Delete) operations. It's built using modern Java and Spring Boot best practices, making it suitable for healthcare applications or as a learning resource for Spring Boot development.

## 🛠 Technologies Used

- **Java 21** - Modern Java LTS version with enhanced performance and features
- **Spring Boot 3.3.5** - Application framework for building production-ready applications
- **Spring Data JPA** - Data persistence and database operations
- **H2 Database** - Lightweight in-memory database for development
- **Spring Validation** - Bean validation for input data
- **Maven** - Dependency management and build automation
- **Mockito** - Mocking framework for unit testing

## 📦 Prerequisites

Before running this application, ensure you have the following installed:

- **Java 21 or higher** - [Download here](https://adoptium.net/)
- **Maven 3.6+** - [Download here](https://maven.apache.org/download.cgi)
- **Git** - [Download here](https://git-scm.com/downloads)

To verify your installations:

```bash
java -version
mvn -version
git --version
```

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/kevvjoo/patient-management-backend.git
cd patient-management-backend
```

### 2. Build the Application

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api/patients
```

### Endpoints

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| GET | `/api/patients` | Retrieve all patients | None |
| GET | `/api/patients/{id}` | Retrieve patient by ID | None |
| POST | `/api/patients` | Create a new patient | Patient JSON |
| PUT | `/api/patients/{id}` | Update existing patient | Patient JSON |
| DELETE | `/api/patients/{id}` | Delete patient by ID | None |

### Request/Response Examples

#### Create Patient (POST)

**Request:**
```json
POST /api/patients
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "dateOfBirth": "1990-05-15",
  "email": "john.doe@example.com",
  "phoneNumber": "+1234567890"
}
```

**Response:**
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "dateOfBirth": "1990-05-15",
  "email": "john.doe@example.com",
  "phoneNumber": "+1234567890",
  "createdAt": "2024-11-29T10:30:00",
  "updatedAt": "2024-11-29T10:30:00"
}
```

#### Get All Patients (GET)

**Request:**
```
GET /api/patients
```

**Response:**
```json
[
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "dateOfBirth": "1990-05-15",
    "email": "john.doe@example.com",
    "phoneNumber": "+1234567890"
  },
  {
    "id": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "dateOfBirth": "1985-08-22",
    "email": "jane.smith@example.com",
    "phoneNumber": "+0987654321"
  }
]
```

#### Update Patient (PUT)

**Request:**
```json
PUT /api/patients/1
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "dateOfBirth": "1990-05-15",
  "email": "john.updated@example.com",
  "phoneNumber": "+1234567890"
}
```

#### Delete Patient (DELETE)

**Request:**
```
DELETE /api/patients/1
```

**Response:**
```
204 No Content
```

### Error Responses

```json
{
  "timestamp": "2024-11-29T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Patient not found with id: 1",
  "path": "/api/patients/1"
}
```

## 💾 Database

This application uses **H2 in-memory database** for development and testing purposes.

### Access H2 Console

1. Navigate to: `http://localhost:8080/h2-console`
2. Use the following credentials:
    - **JDBC URL:** `jdbc:h2:mem:testdb`
    - **Username:** `sa`
    - **Password:** (leave empty)

### Database Configuration

The database is configured in `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
```

**Note:** The H2 database is in-memory, so all data will be lost when the application stops. For production, configure a persistent database like PostgreSQL or MySQL.

## 🧪 Testing

Run all tests:

```bash
mvn test
```

Run specific test class:

```bash
mvn test -Dtest=PatientServiceTest
```

### Test Structure

- **Unit Tests** - Testing service layer logic with Mockito
- **Integration Tests** - Testing API endpoints and database operations

## 📁 Project Structure

```
patient-management-backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/patient_management_backend/
│   │   │       ├── dto/
│   │   │       │   └── PatientDTO.java
│   │   │       ├── model/
│   │   │       │   └── Patient.java
│   │   │       ├── repo/
│   │   │       │   └── PatientRepository.java
│   │   │       ├── service/
│   │   │       │   ├── PatientService.java
│   │   │       ├── web/
│   │   │       │   └── PatientController.java
│   │   │       └── PatientManagementBackend.java
│   │   └── resources/
│   │       ├── application.properties
│   └── test/
│       └── java/
│   │   │   └── com/example/patient_management_backend/
│   │    │      ├── service/
│   │   │       │   └── PatientServiceTest.java
│   │   │       ├── web/
│   │   │       │   └── PatientControllerTest.java
│   │   │       └── PatientManagementBackend.java
├── pom.xml
└── README.md
```

---

**Note:** This is a development setup using H2 in-memory database. For production deployment, configure a persistent database and update security settings accordingly.
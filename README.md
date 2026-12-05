# StudentAPI

RESTful Student Management Web API built with Spring Boot, Spring Data JPA, and Maven.

## Features
- **CRUD Operations**: Endpoints to create, retrieve, update, and delete student records (`Alumno`).
- **Layered Architecture**: Clean separation between Controller, Service, and Repository layers.
- **Spring Data JPA**: Automatic repository implementations and entity mappings.

## Tech Stack
- Java 17+
- Spring Boot 3 / 2.7
- Spring Data JPA
- H2 / PostgreSQL / MySQL
- Maven

## Getting Started

### Prerequisites
- JDK 17+
- Maven 3.8+

### Build and Run
```bash
./mvnw clean spring-boot:run
```

### Endpoints
- `GET /alumnos` - Retrieve all students
- `GET /alumnos/{id}` - Retrieve student by ID
- `POST /alumnos` - Create a new student
- `PUT /alumnos/{id}` - Update existing student
- `DELETE /alumnos/{id}` - Remove student record

## License
MIT

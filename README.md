# StudentAPI

RESTful Student Management Web API built with Spring Boot, Spring Data JPA, and Maven.

## Features
- **CRUD Operations**: Endpoints to create, retrieve, update, and delete student records (`Alumno`).
- **Layered Architecture**: Clean separation between Controller, Service, and Repository layers.
- **Spring Data JPA**: Automatic repository implementations and entity mappings.

## Tech Stack
- Java 17+
- Spring Boot 3.5
- Spring Data JPA
- MariaDB (H2 in memory for the tests)
- Maven

## Getting Started

### Prerequisites
- JDK 17+
- MariaDB with a database named `alumnos`

### Build and Run
```bash
export DB_USERNAME=... DB_PASSWORD=...
./mvnw clean spring-boot:run
```

### Tests
```bash
./mvnw test
```

### Endpoints
- `GET /api/alumnos` - Retrieve all students
- `GET /api/alumnos/{id}` - Retrieve student by ID
- `POST /api/alumnos` - Create a new student
- `PUT /api/alumnos/{id}` - Update existing student
- `PATCH /api/alumnos/{id}/{field}` - Update one field, with body `{"value": ...}`
- `DELETE /api/alumnos/{id}` - Remove student record

## License
MIT

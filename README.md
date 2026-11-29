# IT Help Desk Ticketing System

A Java-based REST API for managing IT support requests, ticket assignment, progress, communication, and reporting.

## Tech stack
- Java 21
- Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- Spring Security (planned authentication and authorization implementation)
- Maven
- OpenAPI / Swagger
- JUnit 5

## Planned functionality
- User accounts and role-based access (requester, technician, administrator)
- Ticket creation, assignment, priority, status and resolution
- Ticket comments and activity history
- Ticket search and filtering
- Dashboard metrics
- Authentication with JWT
- Automated tests

## Run locally

### Requirements
Install Java 21, Maven, and Docker.

### Start PostgreSQL
```bash
docker compose up -d
```

### Run the application
```bash
mvn spring-boot:run
```

API runs at http://localhost:8080. Swagger UI will be available at http://localhost:8080/swagger-ui.html.

### Run tests
```bash
mvn test
```

## Configuration
Environment variables can override database settings:
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Development roadmap
1. Foundation and project setup
2. Database entities and design
3. User management
4. Authentication and security
5. Ticket CRUD
6. Ticket assignment and workflow
7. Comments and history
8. Dashboard and filtering
9. Tests and documentation
10. Deployment

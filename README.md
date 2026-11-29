# IT Help Desk Ticketing System

A REST API built with Java and Spring Boot for managing IT support requests, ticket assignment, communication, workflow tracking and reporting.

## Tech stack
- Java 21
- Spring Boot
- Spring Data JPA / Hibernate
- PostgreSQL
- Spring Security and JWT
- Maven
- OpenAPI / Swagger
- JUnit 5

## Implemented functionality
- User registration and login with JWT
- Role-based access (requester, technician, administrator)
- Ticket creation, viewing, updating and deletion (admin deletion)
- Ticket assignment and status workflow
- Priority management
- Ticket comments and activity history
- Ticket search/filter by status, priority, assignee, unassigned state, and text
- Dashboard statistics scoped to the user's access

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

API runs at http://localhost:8080. Swagger UI: http://localhost:8080/swagger-ui.html.

### Run tests
```bash
mvn test
```

## Configuration
Environment variables:
- `DB_URL` (default: jdbc:postgresql://localhost:5432/helpdesk)
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET` (replace the development fallback before deployment)
- `JWT_EXPIRATION_MS`

## API examples
Optional ticket filters:
- `GET /api/tickets?status=OPEN`
- `GET /api/tickets?priority=CRITICAL`
- `GET /api/tickets?assigneeId=2`
- `GET /api/tickets?unassigned=true`
- `GET /api/tickets?q=printer`

Dashboard: `GET /api/tickets/dashboard`

## Development roadmap
- [x] Foundation and project setup
- [x] Database entities and design
- [x] User management
- [x] Authentication and security
- [x] Ticket CRUD
- [x] Ticket assignment and workflow
- [x] Comments and history
- [x] Dashboard and filtering
- [ ] Automated tests and verification
- [ ] Deployment
- [ ] Portfolio polish

## Verification status
The implementation has not yet been confirmed through a local build, automated test run or live deployment.
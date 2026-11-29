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

### Bootstrap an administrator
The application can create the initial administrator on startup when both `ADMIN_EMAIL` and `ADMIN_PASSWORD` are set. The password must be at least 12 characters. Optional `ADMIN_FIRST_NAME` and `ADMIN_LAST_NAME` variables control the name. Bootstrap skips creation if that email already exists. Do not use the development credentials in production.

## Configuration
Environment variables:
- `DB_URL` (default: jdbc:postgresql://localhost:5432/helpdesk)
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET` (replace the development fallback before deployment)
- `JWT_EXPIRATION_MS`
- `ADMIN_EMAIL` (optional bootstrap)
- `ADMIN_PASSWORD` (optional bootstrap; minimum 12 characters)
- `ADMIN_FIRST_NAME` (optional; default Admin)
- `ADMIN_LAST_NAME` (optional; default System)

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
- [x] Automated test suite added and CI workflow configured (verification pending)
- [ ] Deployment
- [ ] Portfolio polish

## Deployment preparation
- Docker image build configuration is included.
- Render Blueprint (`render.yaml`) provisions a PostgreSQL database and API service.
- Production profile uses Flyway migrations and Hibernate schema validation.
- Health endpoint: `/api/health`.

## Verification status
The local build and manual API workflows have been verified by the project owner. Production deployment configuration has been added but must be validated with a fresh build and deployment. GitHub Actions verification is still pending.
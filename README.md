# Polly Fullstack Starter (Postgres)

Generated: 2025-08-21T11:37:24.689108

## What this contains
- Spring Boot 3 + Java 17
- PostgreSQL + JPA (entities: User, Poll, Vote, Follow)
- Simple Auth endpoints (signup/login) that return a JWT (dev-only)
- Poll APIs: create, get by slug, vote, follow, results
- OpenAPI/Swagger UI available at `/swagger-ui.html`

## How to run locally
1. Create a Postgres DB and set environment variables:
   - DATABASE_URL (jdbc:postgresql://host:5432/dbname)
   - DB_USER
   - DB_PASSWORD
   - JWT_SECRET (optional)

2. Build & run:
   ```bash
   mvn clean package
   java -jar target/polly-fullstack-0.0.1-SNAPSHOT.jar
   ```

## Deploy on Render
- Create a **Postgres** service in Render.
- Create a **Web Service** pointing to this repo.
- Add Environment Variables on Render: `DATABASE_URL`, `DB_USER`, `DB_PASSWORD`, `JWT_SECRET`.
- Build command: `./mvnw clean package`
- Start command: `java -jar target/polly-fullstack-0.0.1-SNAPSHOT.jar`

## Notes
- This starter simplifies security for quick testing: it uses a dev JWT generator and also accepts `X-User-Id` header to simulate logged-in user for endpoints.
- For production, wire up OAuth2 login and proper JWT issuance + validation, enable method security, and protect endpoints properly.

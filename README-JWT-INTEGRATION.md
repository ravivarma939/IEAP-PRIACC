PRIACC Enterprise Platform - JWT Integration (Minimal)

What I added:
- An `auth-service` module with:
  - AuthServiceApplication.java
  - AppUser entity, UserRepository
  - AuthController with /auth/register and /auth/login
  - JwtUtil using jjwt
  - SecurityConfig exposing /auth/** endpoints
  - application.properties default (postgres config)

What I updated:
- Parent pom: added properties and Spring Cloud BOM (so gateway dependency versions will be resolved)
- Created auth-service/pom.xml with required dependencies

How to run:
1. Create a PostgreSQL database `auth_db` and set credentials in
   auth-service/src/main/resources/application.properties

   Example:
     CREATE DATABASE auth_db;
     (or use pgAdmin)

2. From the project root, build:
     mvn clean install -U

3. Start the auth service:
     cd auth-service
     mvn spring-boot:run

4. Register a user:
     POST http://localhost:8090/auth/register
     Body: { "username": "alice", "password": "pass123" }

5. Login to get JWT:
     POST http://localhost:8090/auth/login
     Body: { "username": "alice", "password": "pass123" }
     Response: { "token": "..." }

Next steps (manual):
- Add a JWT validation filter at the API gateway to validate tokens on incoming requests.
- Configure API gateway to forward Authorization header to downstream services.
- Protect endpoints in services by adding a resource server config (or let gateway validate).

Notes:
- Replace security.jwt.secret in properties with a secure 256-bit key in production.
- This is a minimal working integration to get you started quickly.

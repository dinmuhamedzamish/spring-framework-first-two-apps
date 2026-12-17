# First Two Spring Framework Apps (Exercise 16)

This repository contains two Spring Boot 3 / Java 17 Maven applications built for **Exercise 16 — First Two Spring Framework Apps** (Vistula University).

## Projects Overview

| Project | Folder | Focus | Detailed Guide |
| :--- | :--- | :--- | :--- |
| **Task 1 — Web & Thymeleaf App** | `first-project-java-spring/` | `@Controller`, `@ResponseBody`, `@RequestParam` URL parameters, Thymeleaf HTML view, static logo | [Project 1 README](first-project-java-spring/README.md) |
| **Task 2 — REST API + H2 + Swagger** | `first-rest-api-spring/` | Layered CRUD REST API (`201`, `200`, `204`, `404`), `@ControllerAdvice`, Lombok, OpenAPI / Swagger UI, Spring Data JPA + H2 Database | [Project 2 README](first-rest-api-spring/README.md) |

---

## Quick Start

### Run Project 1 (Web + Thymeleaf)
```bash
cd first-project-java-spring
mvn spring-boot:run
```
- `http://localhost:8080/` → Plain text (`@ResponseBody`)
- `http://localhost:8080/greeting?name=Vistula` → Dynamic HTML page using URL query parameter

### Run Project 2 (REST API + Swagger + H2)
```bash
cd first-rest-api-spring
mvn spring-boot:run
```
- **API Base URL:** `http://localhost:8080/api/v1/products`
- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **H2 Database Console:** `http://localhost:8080/console` (`jdbc:h2:mem:testdb`, user `sa`, empty password)

### Run Automated Tests
```bash
cd first-project-java-spring && mvn test
cd ../first-rest-api-spring && mvn test
```

---

## Highlights

### Task 1 — Dynamic URL Parameter (`/greeting?name=Vistula`)
![Project 1 Greeting with URL Parameter](first-project-java-spring/screenshots/03_greeting_with_url_param.png)

### Task 2 — Swagger UI & H2 Database Console
![Swagger UI Overview](first-rest-api-spring/screenshots/01_swagger_ui_overview.png)
![H2 Database Console](first-rest-api-spring/screenshots/04_h2_database_console.png)

See each project's README for full `curl` examples, HTTP status codes (`201 Created`, `200 OK`, `204 No Content`, `404 Not Found`), and all screenshots:
- [first-project-java-spring/README.md](first-project-java-spring/README.md)
- [first-rest-api-spring/README.md](first-rest-api-spring/README.md)

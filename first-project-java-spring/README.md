# First Project Java Spring (Web + Thymeleaf)

A Spring Boot web application demonstrating MVC routing, `@ResponseBody`, dynamic URL query parameters (`@RequestParam`), Thymeleaf HTML template rendering, and static image serving.

## Tech Stack
- **Java 17+**
- **Spring Boot 3.2.5** (`spring-boot-starter-web`, `spring-boot-starter-thymeleaf`)
- **Maven**

## How to Run & Test

### Run from Terminal
```bash
mvn spring-boot:run
```
The server starts on `http://localhost:8080`.

### Run in IntelliJ IDEA
Open `FirstProjectJavaSpringApplication.java` and click **Run**.

### Run Automated Tests
```bash
mvn test
```

---

## Use Cases & Screenshots

### 1. Root Endpoint (`GET /`) — Plain Text via `@ResponseBody`
- **URL:** `http://localhost:8080/`
- **Behavior:** Returns raw text directly in the HTTP response body (`200 OK`) instead of resolving an HTML view, because the method is annotated with `@ResponseBody`.

![Root endpoint output](screenshots/01_root_endpoint.png)

---

### 2. Greeting View with Default Parameter (`GET /greeting`)
- **URL:** `http://localhost:8080/greeting`
- **Behavior:** Because `name` is optional (`required = false, defaultValue = "World"`), Spring injects `"World"` into the Thymeleaf `Model` and renders `greeting.html` along with `/images/vistula.png`.

![Greeting endpoint with default World parameter](screenshots/02_greeting_default.png)

---

### 3. Greeting View with URL Query Parameter (`GET /greeting?name=Vistula`)
- **URL:** `http://localhost:8080/greeting?name=Vistula`
- **Behavior:** Reads the `name` query parameter from the URL address via `@RequestParam`, passes `"Vistula"` to the `Model`, and dynamically renders `"Hello, Vistula!"` with the university logo.

![Greeting endpoint with name=Vistula URL parameter](screenshots/03_greeting_with_url_param.png)

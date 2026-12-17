# First REST API Spring (CRUD + Swagger + H2 Database + Lombok)

A layered Spring Boot REST API for managing `Product` resources, backed by Spring Data JPA and an H2 in-memory SQL database, documented with OpenAPI 3 / Swagger UI, and tested with MockMvc integration tests.

## Tech Stack
- **Java 17+**
- **Spring Boot 3.2.5** (`spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-devtools`)
- **H2 Database** (in-memory SQL database + web console)
- **Springdoc OpenAPI / Swagger UI** (`2.5.0`)
- **Project Lombok** (`1.18.38`)

---

## How to Run & Test

### 1. Start the Application
```bash
mvn spring-boot:run
```
Or open `FirstRestApiSpringApplication.java` in IntelliJ IDEA and click **Run**.  
The API starts on `http://localhost:8080`.

### 2. Run Automated Integration Tests
```bash
mvn test
```
Runs 11 independent MockMvc tests in `FirstRestApiSpringApplicationTests` verifying:
- `POST` (`201 Created`)
- `GET /{id}` (`200 OK`) & `GET` all (`200 OK`, including empty `[]`)
- `PUT /{id}` (`200 OK`)
- `DELETE /{id}` (`204 No Content`)
- Global `404 Not Found` handling on missing IDs for `GET`, `PUT`, and `DELETE`
- OpenAPI (`/v3/api-docs`) and Swagger UI (`/swagger-ui/index.html`) availability

---

## API Endpoints & Tested Outputs

Base URL: `http://localhost:8080/api/v1/products`

| Method | Endpoint | Description | Success Status | Error Status |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/products` | Create a new product | `201 Created` | — |
| `GET` | `/api/v1/products/{id}` | Find product by ID | `200 OK` | `404 Not Found` |
| `GET` | `/api/v1/products` | List all products | `200 OK` | — |
| `PUT` | `/api/v1/products/{id}` | Update product by ID | `200 OK` | `404 Not Found` |
| `DELETE` | `/api/v1/products/{id}` | Delete product by ID | `204 No Content` | `404 Not Found` |

### 1. Create a Product (`POST` → `201 Created`)
```bash
curl -i -X POST http://localhost:8080/api/v1/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop"}'
```
**Output:**
```http
HTTP/1.1 201
Content-Type: application/json

{"id":1,"name":"Laptop"}
```

### 2. Get Product by ID (`GET` → `200 OK`)
```bash
curl -i http://localhost:8080/api/v1/products/1
```
**Output:**
```http
HTTP/1.1 200
Content-Type: application/json

{"id":1,"name":"Laptop"}
```

### 3. Get All Products (`GET` → `200 OK`)
```bash
curl -i http://localhost:8080/api/v1/products
```
**Output:**
```http
HTTP/1.1 200
Content-Type: application/json

[{"id":1,"name":"Laptop"},{"id":2,"name":"Keyboard"},{"id":3,"name":"Mouse"}]
```

### 4. Update a Product (`PUT` → `200 OK`)
```bash
curl -i -X PUT http://localhost:8080/api/v1/products/2 \
  -H "Content-Type: application/json" \
  -d '{"id":2,"name":"Mechanical Keyboard"}'
```
**Output:**
```http
HTTP/1.1 200
Content-Type: application/json

{"id":2,"name":"Mechanical Keyboard"}
```

### 5. Delete a Product (`DELETE` → `204 No Content`)
```bash
curl -i -X DELETE http://localhost:8080/api/v1/products/3
```
**Output:**
```http
HTTP/1.1 204
```

### 6. Error Handling — Non-Existent ID (`GET` / `PUT` / `DELETE` → `404 Not Found`)
```bash
curl -i http://localhost:8080/api/v1/products/999
```
**Output:**
```http
HTTP/1.1 404
Content-Type: application/json

{"message":"Product with 999 not found"}
```

---

## Interactive Swagger UI Verification

- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **OpenAPI JSON Spec:** `http://localhost:8080/v3/api-docs`

### Swagger UI Overview
![Swagger UI Overview](screenshots/01_swagger_ui_overview.png)

### Live `POST /api/v1/products` Returning `201 Created`
![POST 201 Created in Swagger UI](screenshots/02_post_create_201.png)

### Live `GET /api/v1/products/999` Returning `404 Not Found`
![GET 404 Not Found in Swagger UI](screenshots/03_get_not_found_404.png)

---

## Using the H2 Database

The application uses an in-memory **H2 SQL Database** managed by **Spring Data JPA / Hibernate** (`application.properties`):
- **H2 Console URL:** `http://localhost:8080/console`
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **User Name:** `sa`
- **Password:** *(leave empty)*

### Verifying Persisted Data with SQL
After creating (`Laptop`, `Keyboard`, `Mouse`, `Monitor`), updating (`Keyboard` → `Mechanical Keyboard`), and deleting (`Mouse`, ID 3) via the REST API, running `SELECT * FROM PRODUCTS;` in the H2 Console confirms the live database state (`ID = 1, 2, 4`):

![H2 Database Console showing PRODUCTS table](screenshots/04_h2_database_console.png)

### How `ProductRepository` Works Without Written Methods
`ProductRepository` is an empty interface extending `JpaRepository<Product, Long>`. At startup, Spring Data JPA automatically generates a dynamic proxy implementation in memory (backed by `SimpleJpaRepository` and Hibernate's `EntityManager`) that provides `save()`, `findById()`, `findAll()`, and `deleteById()` and translates them into SQL queries automatically.

# Task 2 Product API

This is a small Spring Boot project for working with products. The application exposes REST endpoints, stores data in an H2 in-memory database, and provides Swagger UI for testing requests from the browser.

## Used Tools

- Java 21
- Spring Boot 4.0.6
- Spring Web
- Spring Data JPA
- H2 Database
- SpringDoc OpenAPI 3.0.3
- Maven

## Running the Project

Start the application with:

```bash
./mvnw spring-boot:run
```

The server runs here:

```text
http://localhost:5000
```

Useful pages:

- Main page: `http://localhost:5000/`
- Swagger UI: `http://localhost:5000/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:5000/v3/api-docs`
- H2 console: `http://localhost:5000/console`

Database connection for H2 console:

```text
jdbc:h2:mem:task2db
```

Swagger view:

![Swagger UI](images/swagger.png)

H2 database view:

![H2 console](images/h2-console.png)

## API Path

All product requests use this base address:

```text
/api/v1/products
```

## Request Examples

### 1. Add a product

Method and URL:

```text
POST /api/v1/products
```

Body:

```json
{
  "name": "java"
}
```

Expected result:

```json
{
  "id": 2,
  "name": "java"
}
```

![Create product](images/create-product.png)

### 2. Read one product

Method and URL:

```text
GET /api/v1/products/2
```

Expected result:

```json
{
  "id": 2,
  "name": "java"
}
```

If the id is not in the database, the app returns:

```json
{
  "message": "Product with id 77 was not found"
}
```

![Get product](images/get-product.png)

### 3. Read all products

Method and URL:

```text
GET /api/v1/products
```

Expected result:

```json
[
  {
    "id": 1,
    "name": "java"
  },
  {
    "id": 2,
    "name": "java"
  }
]
```

![Get products](images/get-products.png)

### 4. Edit a product

Method and URL:

```text
PUT /api/v1/products/2
```

Body:

```json
{
  "name": "python"
}
```

Expected result:

```json
{
  "id": 2,
  "name": "python"
}
```

![Update product](images/update-product.png)

### 5. Delete a product

Method and URL:

```text
DELETE /api/v1/products/2
```

Expected result:

```text
204 No Content
```

![Delete product](images/delete-product.png)

## Code Structure

`Task2Application.java`

Starts the Spring Boot application. It also contains OpenAPI information used by Swagger.

```java
@SpringBootApplication
public class Task2Application { }
```

`ProductController.java`

Handles the product HTTP endpoints.

```java
@RestController
@RequestMapping("/api/v1/products")
public class ProductController { }
```

`ProductService.java`

Contains the logic for creating, finding, updating, and deleting products.

`Product.java`

Represents a product stored in the database.

```java
@Entity
@Table(name = "products")
public class Product { }
```

`ProductRepository.java`

Uses Spring Data JPA to work with the database.

```java
public interface ProductRepository extends JpaRepository<Product, Long> { }
```

`ProductMapper.java`

Converts data between request objects, entity objects, and response objects.

`ProductExceptionHandler.java`

Handles errors when a product id does not exist.

```java
@ControllerAdvice
public class ProductExceptionHandler { }
```

## Application Settings

The most important settings are in `application.properties`:

```properties
server.port=5000
spring.h2.console.enabled=true
spring.h2.console.path=/console
spring.datasource.url=jdbc:h2:mem:task2db
spring.jpa.hibernate.ddl-auto=create
spring.jpa.show-sql=true
```

The H2 database works in memory, so all saved products are removed after the application is stopped.

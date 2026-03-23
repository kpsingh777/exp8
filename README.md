# REST API using Spring Boot and MySQL

RESTful API experiment using Spring Boot with MySQL, tested with Postman.

## Prerequisites
- Java 11+
- Maven 3.6+
- MySQL 8.0+
- Postman

## Setup

### Database Configuration
```sql
CREATE DATABASE rest_api_db;
```

Update `src/main/resources/application.properties`:
```properties
server.port=8080
spring.datasource.url=jdbc:mysql://localhost:3306/rest_api_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

### Run Application
```bash
mvn clean install
mvn spring-boot:run
```

Access at: `http://localhost:8080`

## API Endpoints

Base URL: `http://localhost:8080/api`

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/items` | Get all items |
| GET | `/items/{id}` | Get item by ID |
| POST | `/items` | Create item |
| PUT | `/items/{id}` | Update item |
| DELETE | `/items/{id}` | Delete item |

**POST/PUT Request Body:**
```json
{
  "name": "Item Name",
  "description": "Item Description"
}
```

![API Setup](image.png)

## Postman Testing

1. **Create Collection** - File → New → Collection → "REST API Tests"

2. **Add Requests:**

| Name | Method | URL | Body |
|------|--------|-----|------|
| Get All | GET | `http://localhost:8080/api/items` | - |
| Create | POST | `http://localhost:8080/api/items` | `{"name": "Item", "description": "Desc"}` |
| Get by ID | GET | `http://localhost:8080/api/items/1` | - |
| Update | PUT | `http://localhost:8080/api/items/1` | `{"name": "Updated", "description": "New"}` |
| Delete | DELETE | `http://localhost:8080/api/items/1` | - |

**Headers for POST/PUT:**
```
Content-Type: application/json
```

![Postman Test 1](Screenshot%202026-03-10%20161144.png)

![Postman Test 2](Screenshot%202026-03-10%20161201.png)

## Project Structure

```
Rest-Api/
├── src/main/java/com/sample/
│   ├── controller/        # REST controllers
│   ├── service/          # Business logic
│   ├── repository/       # Data access
│   └── model/            # Entities
├── src/main/resources/
│   └── application.properties
├── src/test/             # Tests
└── pom.xml
```

## Troubleshooting

| Problem | Solution |
|---------|----------|
| MySQL connection error | Ensure MySQL is running, check credentials in application.properties |
| Port 8080 already in use | Change `server.port=8081` in application.properties |
| Postman connection refused | Verify Spring Boot app is running and port is correct |

## Build & Test

```bash
mvn clean install          # Build
mvn spring-boot:run        # Run
mvn test                   # Run tests
mvn dependency:tree        # View dependencies
```

## Resources

- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [MySQL Docs](https://dev.mysql.com/doc/)
- [Postman Learning](https://learning.postman.com/)
- [REST API Best Practices](https://restfulapi.net/)

---

**Last Updated:** March 2026

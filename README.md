# Product Service Layer

A Spring Boot application that demonstrates a layered architecture (Controller → Service → Repository) for managing products.

## Features

- Add a new product
- View all products or a single product by ID
- Update product details (name, price, stock)
- Delete a product
- Business logic kept in a dedicated service layer

## Architecture

```
Client → Controller → Service → Repository → Database
```

| Layer      | Responsibility                                  |
|------------|-------------------------------------------------|
| Controller | Handles HTTP requests and responses             |
| Service    | Contains business logic and validation          |
| Repository | Talks to the database using Spring Data JPA     |
| Entity     | Maps Java classes to database tables            |

## Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- Maven
- Database: [MySQL / H2 / PostgreSQL]

## Prerequisites

- JDK 17 or later
- Maven (or use the included `mvnw` wrapper)
- [MySQL, if used]
- Git

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/CHINNAKONDU/Product_Service_Layer.git
cd Product_Service_Layer
```

### 2. Configure the database

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/product_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Run the application

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

The app runs at `http://localhost:8080`.

## API Endpoints

| Method | Endpoint          | Description          |
|--------|-------------------|----------------------|
| POST   | `/products`       | Create a product     |
| GET    | `/products`       | Get all products     |
| GET    | `/products/{id}`  | Get a product by ID  |
| PUT    | `/products/{id}`  | Update a product     |
| DELETE | `/products/{id}`  | Delete a product     |

### Sample request body

```json
{
  "name": "Wireless Mouse",
  "price": 799.00,
  "quantity": 50
}
```

## Project Structure

```
Product_Service_Layer/
├── .mvn/wrapper/
├── src/
│   ├── main/java/        # controller, service, repository, entity
│   └── main/resources/   # application.properties
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Running Tests

```bash
./mvnw test
```

## Author

**CHINNAKONDU** – [GitHub](https://github.com/CHINNAKONDU)

## License

This project is open source and available under the MIT License.

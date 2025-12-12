# GraphQL Shop

This is a Spring Boot application for managing a shop with GraphQL capabilities. The application allows users to perform CRUD operations on products and serves a web interface using Thymeleaf.

## Features

- GraphQL API for product management
- H2 Database (or MySQL) for data persistence
- Spring Data JPA for database interactions
- Thymeleaf for rendering web pages
- Optional DevTools for enhanced development experience

## Getting Started

### Prerequisites

- Java 17
- Maven

### Installation

1. Clone the repository:
   ```
   git clone <repository-url>
   ```

2. Navigate to the project directory:
   ```
   cd graphql-shop
   ```

3. Build the project:
   ```
   mvn clean install
   ```

4. Run the application:
   ```
   mvn spring-boot:run
   ```

### Accessing the Application

- The GraphQL endpoint is available at `http://localhost:8080/graphql`.
- The main web page can be accessed at `http://localhost:8080/`.

### Database Configuration

By default, the application uses H2 in-memory database. To switch to MySQL, update the `application.yml` file with your MySQL database credentials.

### Contributing

Contributions are welcome! Please open an issue or submit a pull request for any enhancements or bug fixes.

### License

This project is licensed under the MIT License. See the LICENSE file for details.
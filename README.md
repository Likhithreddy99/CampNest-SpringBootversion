# CampNest Backend

CampNest is a robust backend application designed for managing and exploring campground data. It has been migrated from an initial MERN stack (MongoDB, Express, React, Node.js) to a highly scalable, production-ready Java Spring Boot architecture backed by PostgreSQL.

## 🚀 Technologies Used

- **Java 17**: The core object-oriented programming language.
- **Spring Boot 4.0.6**: The primary framework for building production-ready Spring applications.
- **Spring Data JPA**: For streamlined data access, providing repository abstractions over JPA (Java Persistence API).
- **Spring Security & JWT**: Comprehensive security framework. Employs JSON Web Tokens (JWT) for stateless authentication and role-based authorization.
- **PostgreSQL**: The relational database used for persistent, reliable data storage.
- **Lombok**: A Java library used to minimize boilerplate code like getters, setters, and constructors.
- **Maven**: The primary dependency management and build automation tool.

## ⚙️ Architecture & Technical Details

This project is structured using the standard Controller-Service-Repository pattern, ensuring separation of concerns:

- **Controllers**: Handle incoming HTTP requests, define API endpoints, and delegate business logic to the service layer.
- **Services**: House the core business rules and operations, orchestrating data flow between controllers and repositories.
- **Repositories**: Interfaces extending Spring Data JPA, responsible for all database interactions and queries.
- **Models/Entities**: JPA entities that map directly to PostgreSQL database tables.
- **Security & Config**: Custom security filters and configurations that implement JWT token generation, validation, and request authorization.

## 🛠️ Setup & Installation

### Prerequisites
- Java Development Kit (JDK) 17 or higher
- Apache Maven 3.6+
- PostgreSQL database server running locally or remotely

### Getting Started

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Likhithreddy99/CampNest-SpringBootversion.git
   cd CampNest-SpringBootversion
   ```

2. **Configure the Database:**
   Update the `src/main/resources/application.properties` (or `application.yml`) file with your PostgreSQL credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/campnest
   spring.datasource.username=your_db_username
   spring.datasource.password=your_db_password
   spring.jpa.hibernate.ddl-auto=update
   ```

3. **Build the Application:**
   Run the following Maven command to resolve dependencies and build the project:
   ```bash
   ./mvnw clean install
   ```

4. **Run the Application:**
   Start the Spring Boot server:
   ```bash
   ./mvnw spring-boot:run
   ```
   The backend server will typically start on `http://localhost:8080`.

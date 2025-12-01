## Employee Management REST API (Spring Boot + JPA + H2/MySQL)

This is a simple but professional **Employee Management REST API** built with **Java, Spring Boot, Spring Data JPA, and H2/MySQL**.
It is perfect for learning, resume projects, and interviews.

### Features

- **Add Employee**
- **View All Employees**
- **View Employee by ID**
- **Update Employee**
- **Delete Employee**
- **Search Employee by name**

### Tech Stack

- **Backend**: Java 17, Spring Boot 3
- **Persistence**: Spring Data JPA
- **Database**: H2 (in-memory, default) or MySQL
- **Build Tool**: Maven

### Project Structure

```text
src/main/java/com/example/employee
 ├── controller     # REST controllers (HTTP layer)
 ├── service        # Business logic layer
 ├── repository     # Data access layer (JPA)
 ├── entity         # JPA entities (database models)
 └── EmployeeApplication.java  # Spring Boot main class
```

### How to Run

1. **Open in IDE** (IntelliJ IDEA / Eclipse / VS Code) as a Maven project.
2. Make sure you have **JDK 17+** installed.
3. Run the main class: `EmployeeApplication`.
4. The app will start on `http://localhost:8080`.

### Using H2 (default)

The project is preconfigured to use an in-memory **H2 database**:

- H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`

See `src/main/resources/application.properties` for details.

### Switch to MySQL (optional)

1. Create a database, e.g. `employee_db`.
2. In `application.properties`, comment out the H2 section and uncomment the MySQL section.
3. Set:
   - `spring.datasource.url=jdbc:mysql://localhost:3306/employee_db`
   - `spring.datasource.username=your-username`
   - `spring.datasource.password=your-password`

### REST Endpoints

| Method | URL                          | Description        |
|--------|------------------------------|--------------------|
| POST   | `/employees`                 | Add employee       |
| GET    | `/employees`                 | Get all employees  |
| GET    | `/employees/{id}`            | Get employee by ID |
| PUT    | `/employees/{id}`            | Update employee    |
| DELETE | `/employees/{id}`            | Delete employee    |
| GET    | `/employees/search?name=John`| Search by name     |

### High-Level Architecture (for interviews)

- **Controller layer**: receives HTTP requests, maps URLs and HTTP methods to Java methods, and delegates work to the service layer.
- **Service layer**: contains business logic and coordinates between controllers and repositories.
- **Repository layer**: talks to the database using Spring Data JPA (no SQL needed for basic CRUD).
- **Entity layer**: defines how Java objects map to database tables using JPA annotations.

You can describe this project in interviews as a **clean layered architecture**: Controller → Service → Repository → Database.



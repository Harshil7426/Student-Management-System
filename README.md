## Student Management System

Student Management System is a simple Spring Boot application that demonstrates a clean layered architecture (Controller → Service → Repository → Entity) for managing student records using Spring Data JPA and MySQL.

**Technologies**
- Spring Boot 3
- Spring Data JPA
- Spring Web
- Spring Validation
- MySQL

**Features**
- Create, update, delete students
- Retrieve student by ID
- List all students
- Search students by department
- Search students by first or last name
- Global exception handling and request validation

**API Endpoints**
- `GET /api/students` — list all students (optional `?name=` query to search by name)
- `GET /api/students/{id}` — get student by id
- `POST /api/students` — create student (JSON body, validation applied)
- `PUT /api/students/{id}` — update student (JSON body, validation applied)
- `DELETE /api/students/{id}` — delete student
- `GET /api/students/department?department=` — search students by department

**Folder structure**
- `src/main/java/com/harshil/studentmanagement/controller` — REST controllers
- `src/main/java/com/harshil/studentmanagement/service` — service interfaces
- `src/main/java/com/harshil/studentmanagement/service/impl` — service implementations
- `src/main/java/com/harshil/studentmanagement/repository` — Spring Data JPA repositories
- `src/main/java/com/harshil/studentmanagement/model` — JPA entities
- `src/main/java/com/harshil/studentmanagement/exception` — global exception handlers and custom exceptions

**Setup**
1. Update database connection in `src/main/resources/application.properties` to match your MySQL settings.
2. Create a database `studentdb` (or change the name in the properties file).
3. Build and run:

```bash
mvn clean package
mvn spring-boot:run
```

The application will start on `http://localhost:8080` by default.

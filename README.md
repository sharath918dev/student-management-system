# Student Management System

A Java-based Student Management System built using a layered architecture with MySQL database integration.

## Features

- Add student
- View all students
- Update student details
- Delete student
- Search student
- Input validation
- MySQL database persistence
- Confirmation before deleting a student
- JDBC-based database connectivity

## Technologies Used

- Java 21
- Maven
- MySQL
- JDBC
- MySQL Connector/J
- Git
- GitHub

## Architecture

The project follows a layered architecture to separate application responsibilities.

```text
StudentManagement
        |
        v
StudentService
        |
        v
StudentDAO
        |
        v
Database
        |
        v
MySQL
```

### Layers

**StudentManagement**
- Application entry point
- Handles user interaction and menu operations

**StudentService**
- Contains business logic
- Performs input validation
- Coordinates operations between the application and DAO layer

**StudentDAO**
- Handles CRUD operations
- Communicates with the MySQL database

**Database**
- Manages the database connection using JDBC

**MySQL**
- Stores persistent student information

## Project Structure

```text
STUDENTMANAGEMENT
│
├── .gitignore
├── README.md
├── pom.xml
├── lib
│   └── mysql-connector-j-26.7.0.jar
│
└── src
    └── main
        ├── java
        │   ├── dao
        │   │   └── StudentDAO.java
        │   │
        │   ├── database
        │   │   └── Database.java
        │   │
        │   ├── model
        │   │   └── Student.java
        │   │
        │   ├── service
        │   │   └── StudentService.java
        │   │
        │   └── StudentManagement.java
        │
        └── resources
            └── application.properties
```

## Database

The application uses MySQL for persistent storage.

### Database

```sql
student_management
```

### Table

```sql
students
```

### Table Structure

| Column | Type | Description |
|---|---|---|
| id | INT | Unique student ID |
| name | VARCHAR(100) | Student name |
| email | VARCHAR(100) | Student email |
| age | INT | Student age |
| course | VARCHAR(100) | Student course |

## Database Setup

Create the database:

```sql
CREATE DATABASE student_management;
```

Select the database:

```sql
USE student_management;
```

Create the students table:

```sql
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    age INT NOT NULL,
    course VARCHAR(100) NOT NULL
);
```

## Configuration

Database configuration is maintained in:

```text
src/main/resources/application.properties
```

Configure the MySQL connection according to your local environment.

Example:

```properties
db.url=jdbc:mysql://localhost:3306/student_management
db.username=root
db.password=your_password
```

> Replace `your_password` with your actual MySQL password.

## Requirements

Before running the application, make sure the following are installed:

- Java JDK 21 or later
- Maven
- MySQL Server
- MySQL Workbench (optional)
- Git

## Build the Project

Open a terminal in the project directory and run:

```bash
mvn clean install
```

## Run the Application

Run the main class:

```text
StudentManagement.java
```

The application provides a console-based menu for managing student records.

## CRUD Operations

The system supports the four fundamental database operations:

```text
CREATE  → Add Student
READ    → View / Search Student
UPDATE  → Update Student Details
DELETE  → Delete Student
```

## Validation

The application performs input validation before processing operations.

Examples include:

- Student name validation
- Email validation
- Age validation
- Course validation
- Confirmation before deleting a student

## Database Flow

```text
User
  |
  v
StudentManagement
  |
  v
StudentService
  |
  v
StudentDAO
  |
  v
Database
  |
  v
JDBC
  |
  v
MySQL
```
## Maven Dependency

The project uses MySQL Connector/J for JDBC database connectivity.

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>9.4.0</version>
</dependency>
```
## Version Control

Git is used for source-code version control and GitHub is used for remote repository hosting.

```text
Local Project
      |
      v
     Git
      |
      v
   GitHub
```

## Future Improvements

- REST API using Spring Boot
- GUI using JavaFX or Swing
- Role-based authentication
- Advanced search and filtering
- Pagination
- Logging
- Unit testing
- Global exception handling
- Docker support
- API documentation

## Author

**Sharath B**

GitHub: https://github.com/sharath918dev

## License

This project is developed for educational and development purposes.
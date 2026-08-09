# Student Management System

A Java-based Student Management System built using a layered architecture with MySQL database integration.

## Features

- Add student
- View all students
- Update student details
- Delete student
- Search student
- Input validation
- Database persistence using MySQL
- Confirmation before deleting a student

## Technologies Used

- Java
- Maven
- MySQL
- JDBC
- MySQL Connector/J
- Git & GitHub

## Architecture

The project follows a layered architecture:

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
## Project Structure

```text
STUDENTMANAGEMENT
├── .gitignore
├── README.md
├── pom.xml
├── lib
└── src
    └── main
        ├── java
        │   ├── dao
        │   │   └── StudentDAO.java
        │   ├── database
        │   │   └── Database.java
        │   ├── model
        │   │   └── Student.java
        │   ├── service
        │   │   └── StudentService.java
        │   └── StudentManagement.java
        └── resources
            └── application.properties
# Student Management System

## Overview

Student Management System is a Spring Boot REST API application developed using Java 17, Spring Boot, Spring Data JPA, Spring Security and MySQL.

The application provides REST APIs to manage Students, Courses, Addresses and Authentication.

---

## Technologies

- Java 17
- Spring Boot 4.0.7
- Spring Security
- Spring Data JPA
- MySQL
- Maven
- Lombok
- Swagger OpenAPI

---

## Features

### Student

- Create Student
- Update Student
- Delete Student
- Get Student By Id
- Get All Students
- Search Student

### Course

- Create Course
- Update Course
- Delete Course
- Get Course By Id
- Get All Courses
- Assign Course to Student
- Remove Course from Student

### Authentication

- Admin Login
- Student Login

---

## Database

Create database

```sql
CREATE DATABASE student_management;
```

Update database credentials inside:

```
application.properties
```

---

## Run Project

```
mvn clean install
mvn spring-boot:run
```

---

## Swagger

```
http://localhost:8080/swagger-ui/index.html
```

---

## Author

Bhuvan C S
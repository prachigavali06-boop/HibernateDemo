# Hibernate Demo – Spring Boot & MySQL

## Project Overview
This project demonstrates the integration of **Spring Boot, Spring Data JPA, Hibernate, and MySQL** to build a Student Management REST API.

It allows users to retrieve students by department and add new student records to a MySQL database. It also demonstrates entity mapping, custom JPQL queries, input validation, and automated repository testing.

## Technologies Used
- Java 27
- Spring Boot 4.2.1
- Spring Data JPA
- Hibernate ORM
- MySQL 8.0
- Maven
- REST API
- JUnit 5
- Jakarta Validation

## Features
- Hibernate entity mapping using `@Entity` and `@Table`.
- Repository implementation using `JpaRepository`.
- Custom JPQL queries using `@Query` and `@Param`.
- Database connectivity with MySQL.
- Retrieve students by department.
- Add new student records through REST APIs.
- Input validation using Jakarta Validation annotations.
- Automated repository tests using JUnit 5.

## Project Structure

```text
HibernateDemo/
├── src/
│   ├── main/
│   │   ├── java/com/prachi/hibernate_demo/
│   │   │   ├── controller/
│   │   │   │   └── StudentController.java
│   │   │   ├── entity/
│   │   │   │   └── Student.java
│   │   │   ├── repository/
│   │   │   │   └── StudentRepository.java
│   │   │   ├── service/
│   │   │   │   └── StudentService.java
│   │   │   └── HibernateDemoApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/prachi/hibernate_demo/
│           ├── HibernateDemoApplicationTests.java
│           └── repository/
│               └── StudentRepositoryTest.java
├── pom.xml
└── README.md
```

## Database Configuration

1. Create a MySQL database:

```sql
CREATE DATABASE college_db;
```

2. Select the database:

```sql
USE college_db;
```

3. Configure your MySQL connection in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/college_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set the `DB_USERNAME` and `DB_PASSWORD` environment variables with your local MySQL credentials before running the application.

Hibernate automatically manages the entity-to-table mapping.

## REST API Endpoints

### 1. Get Students by Department

- **Method:** GET
- **Endpoint:** `/students/department/{department}`

Example:

```http
GET http://localhost:8080/students/department/IT
```

Returns students belonging to the specified department.

### 2. Add a New Student

- **Method:** POST
- **Endpoint:** `/students`
- **Content-Type:** `application/json`

Example request body:

```json
{
  "id": 104,
  "name": "Amit",
  "department": "IT",
  "percentage": 88.5
}
```

The API validates student details before saving the record.

**Validation rules:**
- Student name cannot be blank.
- Department cannot be blank.
- Percentage must be between 0 and 100.

Successful response: HTTP `201 Created`.

Invalid input: HTTP `400 Bad Request`.

## Running the Project

1. Clone the repository:

```bash
git clone https://github.com/prachigavali06-boop/HibernateDemo.git
```

2. Navigate to the project directory:

```bash
cd HibernateDemo
```

3. Configure your MySQL database credentials.

4. Run the Spring Boot application:

```bash
.\mvnw.cmd spring-boot:run
```

5. The application starts at:

```text
http://localhost:8080
```

## Running Tests

Execute the automated tests using:

```bash
.\mvnw.cmd test
```

The repository tests verify:
- Retrieving students by department.
- Returning an empty list when no students match the department.

## Learning Outcomes

- Understanding ORM and Hibernate.
- Integrating Spring Data JPA with MySQL.
- Creating and mapping JPA entities.
- Implementing repository interfaces using `JpaRepository`.
- Writing custom JPQL queries.
- Building REST APIs using Spring Boot.
- Implementing input validation.
- Writing automated repository tests using JUnit.

---

**Project:** Hibernate Demo  
**Purpose:** Java Developer Internship – Day 3 Task  
**Repository:** https://github.com/prachigavali06-boop/HibernateDemo

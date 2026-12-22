# Academic Progress Tracking System

A console-based Java application that manages student academic records using **Java, JDBC, and MySQL**. The application allows users to add, view, and search student records while automatically calculating academic performance.

## Features

- **Add Student:** Register students with their names and five subject marks.
- **View All Students:** Display all student records stored in the database.
- **Search Student:** Search for a student using their name.
- **Automatic Result Calculation:** Calculate total marks, average, grade, and pass/fail status.
- **Database Integration:** Store student records permanently using MySQL.

## Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL
- MySQL Connector/J
- IntelliJ IDEA

## Project Structure

```text
AcademicProgressTrackingSystem/
│
├── Main.java
├── Student.java
├── DBConnection.java
└── README.md
```

## Database Setup

Create a database named `StudentDB` in MySQL.

```sql
CREATE DATABASE StudentDB;

USE StudentDB;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    subject1 INT,
    subject2 INT,
    subject3 INT,
    subject4 INT,
    subject5 INT,
    total INT,
    average DOUBLE,
    grade VARCHAR(5),
    result VARCHAR(10)
);
```

## Database Configuration

Update your MySQL credentials in `DBConnection.java`.

```java
String url = "jdbc:mysql://localhost:3306/StudentDB";
String username = "root";
String password = "your_password";
```

Add the MySQL Connector/J JAR file to your project's dependencies.

## Grading System

| Average Marks | Grade | Result |
|---|---|---|
| 80 – 100 | A | PASS |
| 60 – 79 | B | PASS |
| 40 – 59 | C | PASS |
| Below 40 | D | FAIL |

## How to Run

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Add the MySQL Connector/J library.
4. Create the database and students table using the SQL queries above.
5. Configure your MySQL username and password in `DBConnection.java`.
6. Run `Main.java`.

## Concepts Implemented

- Object-Oriented Programming (OOP)
- Classes and Constructors
- Arrays and Loops
- Conditional Statements
- Exception Handling
- JDBC Connectivity
- PreparedStatement and ResultSet
- SQL CRUD Operations

## Future Enhancements

- Update student records.
- Delete student records.
- Search students using their ID.
- Generate academic performance reports.

---

**Developed using Java, JDBC, and MySQL.**

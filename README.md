# Student Management System (Java + JDBC + MySQL)

A simple console-based CRUD application to manage student records, built with
core Java and JDBC, backed by a MySQL database.

## Project Structure

```
StudentManagementSystem/
├── schema.sql                     -> SQL script to create the database & table
├── Student.java                   -> Model class (POJO)
├── DBConnection.java               -> JDBC connection utility
├── StudentDAO.java                -> CRUD operations (Data Access Object)
├── StudentManagementSystem.java   -> Main class with console menu
└── README.md
```

## Features

- Add a new student
- View all students
- Search students by name (partial match)
- Update an existing student's details
- Delete a student by ID

## Prerequisites

1. **JDK 17+** installed and on your PATH.
2. **MySQL Server** installed and running.
3. **MySQL Connector/J** (JDBC driver) — download the jar:
   https://dev.mysql.com/downloads/connector/j/
   (e.g. `mysql-connector-j-8.x.x.jar`)

## Setup Steps

### 1. Create the database
Open a MySQL client (e.g. MySQL Workbench, `mysql` CLI) and run:
```bash
mysql -u root -p < schema.sql
```
This creates the `student_db` database and the `students` table, with two
sample rows.

### 2. Configure the connection
Open `DBConnection.java` and update these constants with your own MySQL
credentials:
```java
private static final String URL = "jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

### 3. Compile

Place the `mysql-connector-j-x.x.x.jar` in the project folder, then compile:

**Windows:**
```bash
javac -cp ".;mysql-connector-j-8.x.x.jar" *.java
```

**Linux / macOS:**
```bash
javac -cp ".:mysql-connector-j-8.x.x.jar" *.java
```

### 4. Run

**Windows:**
```bash
java -cp ".;mysql-connector-j-8.x.x.jar" StudentManagementSystem
```

**Linux / macOS:**
```bash
java -cp ".:mysql-connector-j-8.x.x.jar" StudentManagementSystem
```

## Sample Menu

```
=========================================
       STUDENT MANAGEMENT SYSTEM
=========================================
1. Add Student
2. View All Students
3. Search Student by Name
4. Update Student
5. Delete Student
6. Exit
=========================================
Enter your choice:
```

## Notes

- All database queries use `PreparedStatement` to prevent SQL injection.
- The `email` column has a `UNIQUE` constraint — inserting a duplicate email
  will fail (the DAO will print an error rather than crash).
- If you're using an IDE (IntelliJ IDEA / Eclipse), simply add the
  `mysql-connector-j` jar to your project's build path/dependencies instead
  of using the manual `-cp` flag, then run `StudentManagementSystem.main()`.
- To extend this project, consider adding: a `Course` table with a foreign
  key relationship, input validation (e.g. email format, phone length), or a
  Swing/JavaFX GUI on top of the existing `StudentDAO`.

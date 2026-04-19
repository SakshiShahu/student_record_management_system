# Student Record Management System
**Java + MySQL + JDBC | Console Application | Full CRUD**

---

## What This Project Does
A console-based application to manage student records with full CRUD:
- ➕ Add a new student
- 📋 View all students
- 🔍 Search student by roll number
- ✏️ Update branch and marks
- 🗑️ Delete a student

---

## Project Structure
```
src/
├── Student.java          → Model class (Encapsulation)
├── DatabaseConnection.java → DB connection (Abstraction + Singleton)
├── StudentDAO.java       → All CRUD operations (Abstraction)
└── Main.java             → Menu + user input (entry point)
database.sql              → Run this in MySQL first
```

---

## How to Run

### Step 1 — Set up MySQL
1. Open MySQL Workbench
2. Open `database.sql` and run it (creates database + table + sample data)

### Step 2 — Download MySQL Connector
- Download `mysql-connector-java-8.x.x.jar` from:
  https://dev.mysql.com/downloads/connector/j/
- Choose "Platform Independent" → download the ZIP → extract the JAR file

### Step 3 — Update your password
Open `DatabaseConnection.java` and change:
```java
private static final String PASSWORD = "your_password";
```
to your actual MySQL root password.

### Step 4 — Compile
Open terminal in the `src/` folder and run:
```bash
javac -cp .;path\to\mysql-connector.jar *.java        # Windows
javac -cp .:path/to/mysql-connector.jar *.java         # Mac/Linux
```

### Step 5 — Run
```bash
java -cp .;path\to\mysql-connector.jar Main            # Windows
java -cp .:path/to/mysql-connector.jar Main            # Mac/Linux
```

---

## OOPs Concepts Used
| Concept | Where |
|---|---|
| Encapsulation | Student.java — private fields + getters/setters |
| Abstraction | DatabaseConnection.java, StudentDAO.java — hides DB logic |
| Object creation | new Student(), new StudentDAO() in Main.java |

---

## Tech Stack
- **Language:** Java
- **Database:** MySQL
- **Connectivity:** JDBC (PreparedStatement, ResultSet)
- **IDE:** VS Code / IntelliJ / Eclipse

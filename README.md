# Employee Management System

A desktop app for keeping employee records, written in Java (Swing) with a SQLite database.

## Features
- Add an employee with ID, name, department, join date, gender, contact, email, salary and address
- Update an employee's details
- Delete an employee by ID
- Search for an employee
- View all records in a table

## Tech
Java, Swing, JDBC, SQLite (sqlite-jdbc driver included)

## Running it
From the `Employee Management System` folder:
```
javac -cp sqlite-jdbc-3.40.0.0.jar -d bin Project/*.java
java -cp "bin:sqlite-jdbc-3.40.0.0.jar" Project.EmployeeManagement
```
On Windows, use `;` instead of `:` in the classpath. The app creates `EmployeeDB.db` and its table on first run.

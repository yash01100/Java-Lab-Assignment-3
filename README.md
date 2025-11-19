
content = """
Student: Yash Raj
Roll No: 2401010008
Program: B.Tech CSE Core
Faculty: Lucky Verma

Project Overview
This project is a menu-driven Student Grade Management System built using:
- Java
- JDBC (MySQL/H2 Database)
- OOP Concepts
- CRUD Operations

It allows you to manage:
- Students
- Subjects
- Grades
- GPA Calculation
The system uses a database for storing student details and their grades.

Features
✔ Add Student
✔ Add Grade
✔ Calculate GPA
✔ Display Students
✔ Display Grades
✔ Database Connectivity using JDBC

Technologies Used
- Java
- MySQL or H2 Database
- JDBC
- OOP Concepts

Database Setup
1. Create Database:
   CREATE DATABASE studentdb;
   USE studentdb;

2. Create Students Table:
   CREATE TABLE students (
       id INT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(100)
   );

3. Create Grades Table:
   CREATE TABLE grades (
       id INT AUTO_INCREMENT PRIMARY KEY,
       student_id INT,
       subject VARCHAR(100),
       grade DOUBLE,
       FOREIGN KEY (student_id) REFERENCES students(id)
   );

JDBC Configuration
Update these in the GradeManager code:
URL: jdbc:mysql://localhost:3306/studentdb
USER: root
PASSWORD: password

How to Run
1. Install MySQL or H2 database.
2. Create required tables.
3. Add mysql-connector jar to classpath.
4. Compile and run:
   javac GradeManager.java
   java GradeManager

Menu Preview
1. Add Student
2. Add Grade
3. Calculate GPA
4. Display Students
5. Display Grades
6. Exit

Author
Yash Raj
Roll No: 2401010008
B.Tech CSE Core
"""

for line in content.split("\n"):
    doc.add_paragraph(line)

output_file = "/mnt/data/GradeManager_README.docx"
doc.save(output_file)

output_file

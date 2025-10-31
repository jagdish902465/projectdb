# 🎓 College Admission System

A simple *Java + MySQL* project designed to automate the student admission process based on cutoff marks for various college courses.

---

## 🚀 Overview
The system allows:
- Students to apply for courses.
- Automatic verification of eligibility based on marks.
- Admins to view all applications and approve/reject them.

This project demonstrates *JDBC connectivity, **SQL operations, and **modular Java programming* for database-based applications.

---

## 🧩 Features

✅ Student registration with marks and preferred course  
✅ Eligibility check based on course cutoff marks  
✅ Admin control for viewing and managing admissions  
✅ MySQL database integration using JDBC  
✅ Console-based interface (easy to run and understand)  

---

## ⚙ Tech Stack

| Component | Technology Used |
|------------|----------------|
| Language | Java |
| Database | MySQL |
| Connectivity | JDBC (MySQL Connector JAR) |
| IDE | VS Code / IntelliJ IDEA |
| Tools | Git, GitHub |

---

## 🗄 Database Setup (MySQL)

Run the following SQL commands inside *MySQL Workbench* or your MySQL CLI:

```sql
CREATE DATABASE college_db;
USE college_db;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    marks INT,
    course VARCHAR(100),
    status VARCHAR(20) DEFAULT 'Pending'
);

CREATE TABLE courses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100),
    cutoff INT
);

INSERT INTO courses (course_name, cutoff)
VALUES 
('Computer Science', 85),
('Mechanical', 75),
('Electrical', 70);


🧱 Project Structure
CollegeAdmissionSystem/
│
├── src/
│   ├── DatabaseConnection.java
│   ├── Student.java
│   ├── Admin.java
│   ├── AdmissionSystem.java
│   └── App.java
│
├── lib/
│   └── mysql-connector-j-9.5.0.jar
│
├── bin/                # (Auto-generated compiled files)
│
└── README.md


## How to Run

Open the project folder in VS Code
Ensure MySQL server is running
Update your MySQL
private static final String USER = "root";
private static final String PASS = "yourpassword";
Make sure the MySQL Connector .jar file is inside the lib folder
Run the main file → App.java (or AdmissionSystem.java)
Follow on-screen instructions to register and check admission status


📊 Example Console Output

✅ Connected to MySQL successfully!

Enter student name: Riya
Enter marks: 82
Enter desired course: Mechanical

Checking eligibility...
🎯 Result: Admitted to Mechanical Engineering
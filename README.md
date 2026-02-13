# Lab Attendance Management System (Backend)

🏫 Lab Attendance Management System (Backend)
🚀 Overview

Lab Attendance Management System is a Spring Boot backend application designed to manage student attendance in a laboratory environment.

The system supports student registration, attendance tracking, soft delete functionality, pagination, structured API responses, and global exception handling.
---

🧱 Tech Stack

Language: Java 17

Framework: Spring Boot

Database: MySQL

ORM: Spring Data JPA / Hibernate

Build Tool: Maven

Testing: JUnit 5 & Mockito

Logging: SLF4J + Logback

---

✨ Key Features

✅ Student Registration

✅ Soft Delete Students

✅ Mark Attendance (Single & Bulk)

✅ Attendance Summary

✅ Pagination Support

✅ Global Exception Handling

✅ Standard API Response Format

✅ Proper Logging (SLF4J)

🚧 JWT Authentication (Planned)
---

## 📁 Project Structure
controller/
service/
repository/
entity/
dto/
exception/
config/

---

## 📌 How to Run Locally

1. Clone the repository:
   ```bash
   git clone https://github.com/ravii0111/MiniProject-lab-attendance-system.git

2. Create a database in MySQL:
   CREATE DATABASE labattendance;

3. Update application.properties:
   spring.datasource.url=jdbc:mysql://localhost:3306/labattendance
   spring.datasource.username=root
   spring.datasource.password=
   
4. Run the application:
   mvn spring-boot:run



📡 Example API Endpoints
Method	   Endpoint	              Description
POST	    /students 	            Create a new student
GET	      /students?page=&size=  	List students
DELETE	  /students/{rollno}	    Soft delete student
POST	    /attendance	            Mark attendance
GET	      /attendance	            Get attendance
POST	    /attendance/bulk	      Bulk attendance
GET	      /attendance/summary	    Get summary


🧪 Tests

Unit tests are written using JUnit and Mockito.


📌 Project Status

🚧 Work in Progress

JWT Authentication (Upcoming)

Role-based access control

Swagger API Documentation






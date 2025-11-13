Ironhack Final Project - Java Backend

# 🏗️ HR-Employee-And-Training-Management-App

A Spring Boot application that manages employees, skills, trainings, and enrollments within an organization.

---

## 🚀 Features
- Manage employees and their skills
- Track training sessions and enrolled employees
- Assign skills to employees
- RESTful API endpoints for CRUD operations POST, POST, PUT/PATCH, DELETE

## 🛠️ Technologies Used
- Java 17+
- Spring Boot 3.x
- Spring Data JPA / Hibernate
- MySQL (or H2 for testing)
- Maven / Gradle
- Lombok
- REST APIs with Spring Web


## Controllers and Route

## GET All Employees
http://localhost:8080/api/employees

## GET Employees with a certain SKILL
http://localhost:8080/api/employees/skill/id/4


## GET Enrollment - Enrollment by EmployeeId&TrainingId
http://localhost:8080/api/enrollments/employee/1/training/1

## POST NEW Employee
http://localhost:8080/api/employees

## PATCH - Add Employee & Training to Enrollment
http://localhost:8080/api/enrollments/1/add/employees/2/add/training/3

## DELETE - Delete Employee by ID
http://localhost:8080/api/employees/8

## Presentation Link
https://docs.google.com/presentation/d/1yUtufn8fZU1Tv3wW74lm0iMWmO2hdaStsJ-3gG7ms0g/edit?usp=sharing


## TEAM MEMBERS
- Bee
- Me
- I
- Myself 

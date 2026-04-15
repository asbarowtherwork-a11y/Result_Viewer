# Student Result Viewer Application

## Overview

This is a **Spring Boot web application** that allows:

* Students to **view their results**
* Admin to **add student results**

The project follows a **layered architecture** using Controller, DTO, Entity, Repository.

---

## Features

### Student Features

* View result using:

    * Roll Number
    * Date of Birth
* Displays:

    * Student Details
    * Subject-wise marks
    * Total marks
    * Percentage
    * Pass/Fail status
* Shows message if student not found
* Option to **print result**

---

### Admin Features

* Login using **username & password (hardcoded)**
* Add new student result:

    * Student details
    * Subject-wise marks

---

## Project Structure

```
config/
 ├── ProjectConfig
 ├── SecurityConfig

controller/
 ├── AdminController
 ├── PageController

dto/
 ├── MarksForm
 ├── RequestResultForm
 ├── StudentForm

entity/
 ├── Mark
 ├── Student

repository/
 ├── MarkRepo
 ├── StudentRepo

resources/
 ├── static/
 ├── templates/
 │    ├── admin/
 │    │    └── add_result.html
 │    ├── help.html
 │    ├── index.html
 │    ├── login_page.html
 │    ├── view_result.html
 │    └── view_result_form.html
 └── application.properties
```

---

## Application Flow

### View Result Flow

1. User opens home page

2. Navigates to **View Result**

3. Enters:

    * Roll Number
    * Date of Birth

4. Request goes to Controller

5. Repository fetches student from database

If student exists:

* Fetch marks
* Calculate total and percentage
* Determine pass/fail

If not:

* Redirect with message: *Student not found*

6. Result displayed on UI

---

### Add Result Flow (Admin)

1. Admin logs in (hardcoded credentials)
2. Navigates to **Add Result**
3. Enters student details and marks
4. Data is saved in database

---

## Security

* Implemented using **Spring Security**
* Basic login authentication
* Credentials are hardcoded
* No role-based access control

---

## 🗄️ Database Design

### Student

* id
* name
* rollNumber
* dateOfBirth
* email
* address 
* schoolName 
* photoName 
* standard 
* fatherName 
* gender

### Mark

* id
* marks
* maxMarks
* subjectName 
* feedback 
* grade
* student_id (Foreign Key)

👉 Relationship:

```
One Student → Many Marks
Many Marks -> One student
```

---

## 🛠️ Technologies Used

* Java
* Spring Boot
* Spring MVC
* Spring Data JPA
* Spring Security
* Thymeleaf
* MySQL

---
![Home Page](images/Home_Page.png)
![View Result](images/View_Result.png)
![View Result Action](images/View_Result_Action.png)
![Add Result](images/Add_result.png)
![Admin Add Result](images/Admin_Add_result.png)

---

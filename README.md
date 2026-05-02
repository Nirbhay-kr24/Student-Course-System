# 🧑‍🎓Student Course Management System

A Spring Boot web application to manage Students and Courses, demonstrating CRUD operations, JPA relationships, JSP-based UI, and unit testing.



## Features

- Create new students  
- View all students  
- Update student details  
- Many-to-Many relationship (Student ↔ Course)  
- Custom INNER JOIN query using JPA  
- JSP-based UI with basic styling  
- H2 in-memory database  
- Unit testing using JUnit and Mockito  


## Tech Stack

- Java 21  
- Spring Boot  
- Spring Data JPA  
- Hibernate  
- JSP + JSTL  
- H2 Database  
- Maven  


## Project Structure

```

Student-Course-System
│
├── src
│   ├── main
│   │   ├── java/com/nirbhay/studentcourse
│   │   │   ├── controller
│   │   │   │   └── StudentController.java
│   │   │   │
│   │   │   ├── entity
│   │   │   │   ├── Student.java
│   │   │   │   └── Course.java
│   │   │   │
│   │   │   ├── repository
│   │   │   │   ├── StudentRepository.java
│   │   │   │   └── CourseRepository.java
│   │   │   │
│   │   │   ├── service
│   │   │   │   └── StudentService.java
│   │   │   │
│   │   │   └── Main.java
│   │   │
│   │   ├── resources
│   │   │   ├── application.properties
│   │   │   └── data.sql
│   │   │
│   │   └── webapp
│   │       └── WEB-INF
│   │           └── views
│   │               ├── list.jsp
│   │               ├── add.jsp
│   │               ├── update.jsp
│   │               └── error.jsp
│   │
│   └── test
│       └── java/com/nirbhay/studentcourse/service
│           └── StudentServiceTest.java
│
├── pom.xml
└── .gitignore

```


## Entity Relationship

- Student and Course have a **Many-to-Many relationship**
- Implemented using a join table: `student_course`



## How to Run

### 1. Clone Repository

```bash
git clone https://github.com/<your-username>/student-course-system.git
````



### 2. Navigate to Project

```bash
cd student-course-system
```



### 3. Run Application

```bash
mvn spring-boot:run
```



### 4. Open in Browser

```bash
http://localhost:8080/
```



## Database

* H2 in-memory database is used
* Access console at:

```bash
http://localhost:8080/h2-console
```




## Key Endpoints

| Endpoint                 | Description       |
| ------------------------ | ----------------- |
| `/`                      | View all students |
| `/add`                   | Add student form  |
| `/save`                  | Save new student  |
| `/edit/{id}`             | Edit student      |
| `/update`                | Update student    |
| `/students-with-courses` | View JOIN data    |




## Testing

* Unit testing implemented using:

  * JUnit 5
  * Mockito

Test file:

```bash
StudentServiceTest.java
```




## Challenges Faced

* JSP configuration issues in Spring Boot
* Database initialization order problem
* Primary key conflicts in data.sql
* Entity relationship mapping issues
* Service and test method mismatches
* Git branch and repository setup issues
  



## Conclusion

This project demonstrates a complete Spring Boot application with CRUD operations, database relationships, and layered architecture. It highlights integration between backend, database, and frontend using JSP, providing a solid understanding of full-stack development.




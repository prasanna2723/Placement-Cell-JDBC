# Placement Cell Candidate Management System

## Project Overview

The Placement Cell Candidate Management System is a Java-based web application designed to simplify candidate registration and placement information management in educational institutions.

The system allows candidates to create an account, log in securely and store their academic and professional details, including CGPA, technical skills, company name and job role.

The application uses JDBC to establish communication between Java Servlets and the MySQL database.

## Objectives

- Simplify candidate registration.
- Maintain candidate information in a centralized database.
- Provide secure login authentication.
- Reduce manual placement record management.
- Implement a structured and maintainable application architecture.

## Key Features

- Candidate sign-up and registration.
- Secure password hashing.
- Duplicate username prevention.
- Login authentication.
- Session-based access control.
- Candidate CGPA and skills management.
- Company and job role information.
- Registered candidate dashboard.
- Automatic ID and registration timestamp.
- Logout functionality.
- SQL injection prevention using PreparedStatement.

## Technologies Used

| Technology | Purpose |
|---|---|
| HTML | Web page structure |
| CSS | User interface design |
| JavaScript | Status message display |
| Java | Application logic |
| Java Servlet | Request and response handling |
| JDBC | Database connectivity |
| MySQL | Database management |
| Apache Tomcat 9 | Application server |
| Eclipse IDE | Project development |
| GitHub | Source code management |

## System Architecture

The application follows a layered architecture:

- **Model:** Stores candidate information.
- **DAO:** Performs database operations.
- **Servlet:** Handles user requests and responses.
- **Util:** Manages database connectivity.

## Database Fields

- Candidate ID
- Username
- Password
- Email
- CGPA
- Technical Skills
- Company
- Job Role
- Created Date

## Installation and Execution

1. Clone or download this repository.
2. Import the project into Eclipse IDE.
3. Create the MySQL database using database.sql.
4. Add MySQL Connector/J to WEB-INF/lib.
5. Configure database credentials in DBUtil.java.
6. Configure Apache Tomcat 9.
7. Run the project on the server.
8. Open http://localhost:8080/JDBC/

## Future Enhancements

- Placement administrator dashboard.
- Candidate profile editing.
- Resume upload functionality.
- Company-wise candidate filtering.
- CGPA-based eligibility checking.
- Placement report generation.
- Email notifications.
- Interview scheduling.

## Conclusion

This project demonstrates the practical implementation of Java Servlets, JDBC, database connectivity, authentication and layered software architecture. It provides a foundation for developing a complete college placement management application.

## Developed For

Web Application Development Laboratory – Exercise 4

## Project Type

Academic Mini Project | Java Full Stack Web Application

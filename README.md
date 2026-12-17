# Hostel Management System

A Java Servlet-based Hostel Registration and Login System integrated with MySQL. This project allows users to create accounts, log in securely through a basic authentication flow, and view registered hostel users.

## Features

- User registration with username, password, and email.
- User login and authentication.
- Session management using HTTP sessions.
- Display of registered hostel users.
- MySQL database connectivity using JDBC.

## Technologies Used

- Java
- Java Servlets
- HTML
- CSS
- MySQL
- JDBC
- Apache Tomcat 9
- Eclipse IDE

## Project Structure

```text
Hostel-Management-System/
└── src/
    └── main/
        ├── java/
        │   └── in/kit/wad/
        │       ├── dao/
        │       ├── model/
        │       ├── servlet/
        │       └── util/
        └── webapp/
            ├── login.html
            ├── signup.html
            └── WEB-INF/
                └── lib/
                    └── mysql-connector-j-9.4.0.jar
```

## Database Configuration

Database name: `hostel_db`

Table name: `hostel_users`

The table contains the following columns:

- `id`
- `username`
- `password`
- `email`
- `created_at`

## Setup and Execution

1. Clone or download this repository.
2. Import the project into Eclipse as a Dynamic Web Project.
3. Configure Apache Tomcat 9.
4. Set up the MySQL database and `hostel_users` table using the SQL script.
5. Add the MySQL Connector/J library to the project's build path.
6. Configure the database credentials using the required environment variables.
7. Run the project on the Tomcat server.

## Author

**Aiyeshwarya**

College Register Number: `721225ITDA02`

---

*This project was developed as part of a college Web Application Development assignment.*

# Login & Registration System

A full-stack Login and Registration application developed using **Angular, Spring Boot, and MySQL**. This project demonstrates frontend development, backend REST API integration, database connectivity, form validation, and user authentication.

---

## 📌 Project Overview

The Login & Registration System allows users to create an account and securely log in using their registered credentials.

The application is developed using Angular for the frontend, Spring Boot for the backend, and MySQL for database management.

The main objective of this project is to implement an end-to-end authentication module by connecting the frontend, backend, and database.

## 🚀 Technologies Used

### Frontend
- Angular
- TypeScript
- HTML5
- CSS3
- Angular Reactive Forms
- Angular Router
- HttpClient

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- Maven
- REST APIs

### Database
- MySQL

### Development Tools
- Visual Studio Code
- IntelliJ IDEA / Eclipse
- MySQL Workbench
- Postman
- Git
- GitHub
- Node.js
- Angular CLI

---

## ✨ Features

### 1. User Registration
- New users can create an account.
- Registration form with required fields.
- Form validation using Angular Reactive Forms.
- Validation for email and password.
- Backend API integration.
- User details stored in the MySQL database.

### 2. User Login
- Existing users can log in using their credentials.
- Login form validation.
- Backend authentication through REST APIs.
- Validation of registered user credentials.
- Error handling for invalid login details.

### 3. Form Validation
- Required field validation.
- Email format validation.
- Password validation.
- Display of validation error messages.
- Reactive Forms implementation.

### 4. Frontend and Backend Integration
- Angular communicates with Spring Boot through HTTP requests.
- REST API integration using Angular HttpClient.
- Backend processes user requests.
- MySQL stores and retrieves user information.

---

## 🏗️ Project Architecture

The application follows a three-layer architecture:

```text
        Angular Frontend
               |
               |
          HTTP Requests
               |
               |
       Spring Boot Backend
               |
               |
          Spring Data JPA
               |
               |
          MySQL Database
```

### Workflow

1. The user opens the Angular application.
2. The user navigates to the Registration or Login page.
3. Angular validates the entered information.
4. Angular sends an HTTP request to the Spring Boot backend.
5. Spring Boot processes the request.
6. Spring Data JPA communicates with MySQL.
7. The backend returns an appropriate response.
8. Angular displays the response to the user.

---

## 📂 Project Structure

### Frontend (Angular)

```text
frontend/
│
├── src/
│   ├── app/
│   │   ├── components/
│   │   │   ├── login/
│   │   │   │   ├── login.ts
│   │   │   │   ├── login.html
│   │   │   │   └── login.css
│   │   │   │
│   │   │   └── register/
│   │   │       ├── register.ts
│   │   │       ├── register.html
│   │   │       └── register.css
│   │   │
│   │   ├── services/
│   │   │   └── auth.ts
│   │   │
│   │   ├── app.config.ts
│   │   ├── app.routes.ts
│   │   ├── app.ts
│   │   └── app.html
│   │
│   ├── index.html
│   ├── styles.css
│   └── main.ts
│
├── angular.json
├── package.json
└── tsconfig.json
```

### Backend (Spring Boot)

```text
backend/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── entity/
│   │   │       └── LoginApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
└── mvnw
```

*Note: The directory structure above is illustrative. Adjust package names and filenames to match your actual project.*

---

## ⚙️ Installation and Setup

Follow these steps to run the project locally.

### Prerequisites

Install the following software:

- Node.js and npm
- Angular CLI
- Java JDK
- Maven
- MySQL Server
- Visual Studio Code or IntelliJ IDEA

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

Navigate to the project directory:

```bash
cd YOUR_PROJECT_FOLDER
```

### Step 2: Configure MySQL Database

Open MySQL Workbench or MySQL Command Line.

Create a database:

```sql
CREATE DATABASE login_db;
```

Update the database configuration in the Spring Boot `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/login_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

Replace the username and password with your MySQL credentials.

### Step 3: Run the Backend

Navigate to the backend directory:

```bash
cd backend
```

Run the Spring Boot application using Maven:

```bash
mvn spring-boot:run
```

The backend application will start on:

```text
http://localhost:8080
```

### Step 4: Run the Frontend

Open another terminal and navigate to the Angular frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the Angular development server:

```bash
ng serve
```

Open your browser:

```text
http://localhost:4200
```

The application will now be accessible locally.

---

## 🔗 API Integration

The Angular frontend communicates with the Spring Boot backend through REST APIs.

The authentication module includes the following operations:

| Operation | Description |
|---|---|
| User Registration | Creates a new user account |
| User Login | Authenticates an existing user |
| Database Storage | Stores user information |
| Validation | Checks user input and credentials |

**Note:** Add your actual API endpoint URLs and HTTP methods here after confirming the backend controller mappings.

---

## 🗄️ Database

MySQL is used as the relational database.

The database stores user registration information and supports login authentication.

Example user table structure:

| Column | Description |
|---|---|
| id | Unique user ID |
| name | User's name |
| email | User's email address |
| password | Securely stored password hash |

The actual table structure depends on the backend entity configuration.

---

## 🧪 Testing

The application can be tested using the following scenarios:

| Test Case | Expected Result |
|---|---|
| Register with valid details | User registration successful |
| Register with empty fields | Validation errors displayed |
| Register with invalid email | Email validation error |
| Login with valid credentials | Login successful |
| Login with incorrect credentials | Error message displayed |
| Login with empty fields | Required field errors displayed |
| Backend unavailable | Appropriate error handling |

Postman can also be used to test the backend REST APIs independently.

---

## 🔒 Security Considerations

- Validate user input on both frontend and backend.
- Store passwords using a secure password-hashing mechanism such as BCrypt.
- Never store plain-text passwords.
- Avoid committing database passwords or other sensitive credentials to GitHub.
- Configure appropriate CORS policies.
- Use HTTPS in production environments.

---

## 🎯 Learning Outcomes

Through this project, I gained practical experience in:

- Developing standalone Angular components.
- Implementing Angular Reactive Forms.
- Creating Login and Registration interfaces.
- Implementing frontend form validation.
- Understanding Angular services and dependency injection.
- Developing REST APIs using Spring Boot.
- Understanding Spring Data JPA and Hibernate.
- Connecting Spring Boot with MySQL.
- Integrating Angular with Spring Boot.
- Testing REST APIs using Postman.
- Managing source code using Git and GitHub.

---

## 🔮 Future Enhancements

The following features can be implemented to improve the application:

- JWT-based authentication.
- Forgot Password functionality.
- Password reset through email.
- User profile management.
- Role-based authorization.
- User dashboard.
- Logout functionality.
- Improved security and authentication mechanisms.

---

## 👨‍💻 Developer

**Project Name:** Login & Registration System

**Project Type:** Full Stack Web Development

**Technologies:** Angular, Java, Spring Boot, MySQL

**Purpose:** Internship Assignment

---

## 📜 License

This project is developed for educational and internship purposes.


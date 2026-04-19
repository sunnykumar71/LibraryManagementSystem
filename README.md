# 📚 Library Management System

A backend application built using **Spring Boot** that provides RESTful APIs for managing a library system. It supports authentication, authorization, and full CRUD operations for managing books and users.

---

## 🚀 Tech Stack

* **Backend:** Java, Spring Boot
* **Security:** Spring Security + JWT Authentication
* **Database:** MySQL
* **Build Tool:** Maven
* **API Testing:** Postman

---

## ✨ Features

* 🔐 User Signup & Login with JWT Authentication
* 👤 Role-based Access Control (Admin / User)
* 📚 Book Management (Create, Read, Update, Delete)
* ✅ Input Validation & Exception Handling
* 🔄 RESTful API Design

---

## 📂 Project Structure

```bash
src/
 ├── controller       # REST Controllers
 ├── service          # Business Logic
 ├── repository       # Database Access (JPA)
 ├── entity           # Entity Classes
 ├── dto              # Data Transfer Objects
 ├── security         # JWT & Security Config
 └── exception        # Custom Exception Handling
```

---

## ⚙️ Setup & Run Locally

### 1. Clone the Repository

```bash
git clone https://github.com/sunnykumar71/LibraryManagementSystem.git
cd LibraryManagementSystem
```

### 2. Configure Database

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

Server will start at:
👉 http://localhost:8082

---

## 🔐 Authentication Flow (JWT)

1. User registers using `/auth/signup`
2. User logs in via `/auth/login`
3. Server generates a JWT token
4. Token is sent in headers for secured APIs

Example Header:

```bash
Authorization: Bearer <your_token>
```

---

## 📌 API Endpoints

### 🔑 Auth APIs

* `POST /auth/signup` → Register new user
* `POST /auth/login` → Login & get JWT
* `POST /admin/librarian -> Create LIBRARIAN BY ADMIN Only

### 📚 Book APIs

* `GET /books` → Get all books    // view only ADMIN, LIBRARIAN
* `GET /books/{id}` → Get book by ID  
* `POST /books` → Add new book
* `PUT /books/{id}` → Update book
* `DELETE /books/{id}` → Delete book

---

## 🧪 Sample Request (Login)

```json
{
  "username": "sunny",
  "password": "1234"
}
```

---

## 📸 Future Enhancements

* 🌐 Frontend Integration (React.js)
* 📊 Swagger API Documentation
* ☁️ Deployment (Render / Railway)
* 📖 Borrow & Return Book Feature

---

## 👨‍💻 Author

**Sunny Kumar**

* Passionate Java Full Stack Developer
* Skilled in Spring Boot, MySQL, REST APIs

---

## ⭐ If you like this project

Give it a star on GitHub ⭐

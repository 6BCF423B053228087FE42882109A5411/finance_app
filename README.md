# 💰 Finance Dashboard Backend API

## 📌 Overview

This project is a backend system for managing financial transactions with role-based access control and dashboard analytics. It is built using Spring Boot and follows clean architecture principles.

---

## 🚀 Tech Stack

* Java
* Spring Boot
* Spring Data JPA (Hibernate)
* MySQL
* Swagger (OpenAPI)

---

## 🔐 Roles & Access Control

* **ADMIN** → Full access (CRUD operations)
* **ANALYST** → View + dashboard analytics
* **VIEWER** → Read-only access

---

## 📊 Features

### 👤 User Management

* Create users with roles (ADMIN / ANALYST / VIEWER)

### 💰 Transaction Management

* Create, read, update, delete transactions
* Fields: amount, type (INCOME/EXPENSE), category, date

### 🔍 Filtering

* Filter by type
* Filter by category
* Filter by date range

### 📊 Dashboard APIs

* Total Income
* Total Expense
* Net Balance
* Category-wise aggregation
* Recent transactions

### 🔐 Access Control

* Role-based restrictions implemented in service layer

### ⚠️ Validation & Error Handling

* Input validation using annotations
* Global exception handler for clean error responses

---

## 🔗 API Endpoints

### 👤 Users

* POST `/users`
* GET `/users`

### 💰 Transactions

* POST `/transactions`
* GET `/transactions`
* GET `/transactions/{id}`
* DELETE `/transactions/{id}`

### 🔍 Filters

* GET `/transactions/filter?type=INCOME`
* GET `/transactions/filter?category=Food`
* GET `/transactions/date-range?start=2026-04-01&end=2026-04-30`

### 📊 Dashboard

* GET `/dashboard/summary`
* GET `/dashboard/category-wise`
* GET `/dashboard/recent`

---

## ⚙️ Setup Instructions

1. Clone the repository

2. Create MySQL database:

   ```sql
   CREATE DATABASE finance_db;
   ```

3. Update `application.properties`:

    * username
    * password

4. Run the Spring Boot application

---

## 📖 Swagger UI

Access API documentation:

👉 http://localhost:8080/swagger-ui.html

---

## 💡 Assumptions

* Authentication is simplified for assignment purposes
* Role-based access is handled at service level

---

## ✨ Future Improvements

* JWT Authentication
* Pagination
* Advanced search
* Frontend integration

---

## 👨‍💻 Author

Sanjay M

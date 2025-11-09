
# 🏬 ShopHub Microservices System  

A **Production-Grade Java Microservices Project** built with **Spring Boot 3.5**, **Spring Cloud**, **Eureka**, and **API Gateway**.  
This system demonstrates how independent services (Product & Order) communicate seamlessly using service discovery and routing.

---


## 🧭 Overview

**ShopHub** is a distributed microservices-based system built to simulate a real-world e-commerce backend.

It consists of:
- Independent microservices (Product & Order)
- Central service registry (Eureka)
- Gateway routing
- Isolated databases for each microservice

🧠 *Each service can run, scale, or deploy independently.*

---

## 🏗️ Architecture

```

```
      [ CLIENT / POSTMAN ]
                |
                ▼
    🧱 API Gateway (8080)
       ┣━━ Routes → Product-Service (8081)
       ┗━━ Routes → Order-Service (8082)
                |
                ▼
       🧭 Eureka Server (8761)
```

````

🗄️ Databases:
- `shophub_product` — Product Service DB
- `shophub_order` — Order Service DB

---

## ⚙️ Tech Stack

| Category | Technology |
|-----------|-------------|
| Language | Java 17 |
| Framework | Spring Boot 3.5.7 |
| Cloud | Spring Cloud 2025.0.0 |
| Service Registry | Eureka Server |
| Gateway | Spring Cloud Gateway |
| Database | MySQL 8+ |
| ORM | Spring Data JPA |
| Communication | REST (via RestTemplate) |
| IDE | IntelliJ IDEA |
| Build Tool | Maven |

---

## 📦 Modules Overview

| Module | Port | Description |
|---------|------|-------------|
| **Eureka Server** | `8761` | Service registry for discovery |
| **API Gateway** | `8080` | Routes client requests to microservices |
| **Product Service** | `8081` | Handles product CRUD operations |
| **Order Service** | `8082` | Places and manages orders |

---

## 🚀 Project Setup Guide

### 🧰 Prerequisites
- JDK 17+
- IntelliJ IDEA (or VS Code)
- MySQL running locally
- Maven installed
- Postman (for API testing)

---

### 🪜 Steps to Run Project

#### 1️⃣ Clone Repository
```bash
git clone https://github.com/yourusername/shophub-microservices.git
cd shophub-microservices
````

#### 2️⃣ Start MySQL Databases

Create two databases:

```sql
CREATE DATABASE shophub_product;
CREATE DATABASE shophub_order;
```

#### 3️⃣ Start Each Service (in order)

| Order | Service           | Port | Command                         |
| ----- | ----------------- | ---- | ------------------------------- |
| 1️⃣   | `Eureka Server`   | 8761 | Run `EurekaServerApplication`   |
| 2️⃣   | `Product Service` | 8081 | Run `ProductServiceApplication` |
| 3️⃣   | `Order Service`   | 8082 | Run `OrderServiceApplication`   |
| 4️⃣   | `API Gateway`     | 8080 | Run `ApiGatewayApplication`     |

✅ Verify:
Open → `http://localhost:8761`
All services should appear as **“UP”** in Eureka Dashboard.

---

## 🔌 API Documentation

---

### 🧱 1️⃣ Product Service APIs

**Base URL (without Gateway):**

```
http://localhost:8081/api/products
```

**Base URL (via Gateway):**

```
http://localhost:8080/product-service/api/products
```

#### ➤ Get All Products

`GET /api/products`

```json
[
  {
    "id": 1,
    "name": "iPhone 15",
    "price": 79999.0,
    "quantity": 50
  }
]
```

#### ➤ Get Product by ID

`GET /api/products/{id}`

```json
{
  "id": 1,
  "name": "iPhone 15",
  "price": 79999.0,
  "quantity": 50
}
```

#### ➤ Add Product

`POST /api/products`

```json
{
  "name": "MacBook Pro",
  "price": 159999.0,
  "quantity": 10
}
```

#### ➤ Update Product

`PUT /api/products/{id}`

```json
{
  "name": "MacBook Pro M3",
  "price": 169999.0,
  "quantity": 8
}
```

#### ➤ Delete Product

`DELETE /api/products/{id}`

```json
{
  "message": "Product deleted successfully"
}
```

---

### 🛒 2️⃣ Order Service APIs

**Base URL (without Gateway):**

```
http://localhost:8082/api/orders
```

**Base URL (via Gateway):**

```
http://localhost:8080/order-service/api/orders
```

#### ➤ Place Order

`POST /api/orders?productId={id}&quantity={qty}`
Example:

```
POST /api/orders?productId=1&quantity=2
```

Response:

```json
{
  "id": 1,
  "productId": 1,
  "quantity": 2,
  "totalPrice": 159998.0,
  "orderDate": "2025-11-09T15:25:53.012+00:00"
}
```

#### ➤ Get All Orders

`GET /api/orders`

```json
[
  {
    "id": 1,
    "productId": 1,
    "quantity": 2,
    "totalPrice": 159998.0,
    "orderDate": "2025-11-09T15:25:53.012+00:00"
  }
]
```

#### ➤ Get Order by ID

`GET /api/orders/{id}`

```json
{
  "id": 1,
  "productId": 1,
  "quantity": 2,
  "totalPrice": 159998.0,
  "orderDate": "2025-11-09T15:25:53.012+00:00"
}
```

---

### 🌐 3️⃣ API Gateway Routes

| Route                 | Forwarded To    | Description  |
| --------------------- | --------------- | ------------ |
| `/product-service/**` | Product Service | Product APIs |
| `/order-service/**`   | Order Service   | Order APIs   |

Example:

```
GET  http://localhost:8080/product-service/api/products
POST http://localhost:8080/order-service/api/orders?productId=1&quantity=2
```

---

## 🗄️ Database Schema

### Product Table

| Column   | Type         | Description    |
| -------- | ------------ | -------------- |
| id       | BIGINT       | Primary Key    |
| name     | VARCHAR(255) | Product name   |
| price    | DECIMAL      | Price          |
| quantity | INT          | Stock quantity |

### Order Table

| Column      | Type     | Description      |
| ----------- | -------- | ---------------- |
| id          | BIGINT   | Primary Key      |
| product_id  | BIGINT   | Foreign Key      |
| quantity    | INT      | Ordered quantity |
| total_price | DECIMAL  | Computed price   |
| order_date  | DATETIME | Timestamp        |

---

## 🧠 Sample Flow

### Scenario: Place Order for iPhone 15 (2 qty)

1️⃣ Gateway receives → `/order-service/api/orders?productId=1&quantity=2`
2️⃣ Order-Service calls Product-Service for product info
3️⃣ Validates quantity
4️⃣ Creates order
5️⃣ Saves in MySQL
6️⃣ Returns success response

**Final Output:**

```json
{
  "id": 10,
  "productId": 1,
  "quantity": 2,
  "totalPrice": 159998.0,
  "orderDate": "2025-11-09T17:11:22.015+00:00"
}
```

---

## 🚧 Future Enhancements

| Feature                 | Purpose                      |
| ----------------------- | ---------------------------- |
| 🔐 JWT Security         | Secure API Gateway routes    |
| 📊 ELK Stack            | Centralized log dashboard    |
| ⚙️ Config Server        | Manage configs from Git repo |
| ♻️ Circuit Breaker      | Retry & fallback resilience  |
| 🐳 Docker Compose       | Run all services together    |
| 📈 Grafana + Prometheus | Real-time metrics monitoring |



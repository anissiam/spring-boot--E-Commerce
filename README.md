# E-Commerce Spring Boot Application

A robust REST API for an e-commerce platform built with Java and Spring Boot. This application provides comprehensive features for managing products, categories, shopping carts, and product images.

## 🚀 Features

- **Product Management**: Add, update, delete, and search for products.
- **Category Management**: Organize products into categories.
- **Shopping Cart**: Manage cart items, update quantities, and calculate totals.
- **Image Handling**: Upload, download, and manage product images.
- **Search capabilities**: Filter products by brand, name, and category.

## 🛠 Tech Stack

- **Java**: 21
- **Framework**: Spring Boot 3+
- **Database**: MySQL
- **ORM**: Hibernate / Spring Data JPA
- **Documentation**: SpringDoc OpenAPI (Swagger UI)

## 📚 API Documentation

This project uses Swagger UI for interactive API documentation.

### Accessing Swagger UI
Once the application is running, you can access the Swagger UI at:
👉 **[http://localhost:9191/swagger-ui/index.html](http://localhost:9191/swagger-ui/index.html)** (or `/swagger-ui.html`)

### API Endpoints Overview

The base URL for all API endpoints is `/api/v1`.

| Module | Endpoint | Description |
| :--- | :--- | :--- |
| **Authentication** | `/auth/login` | Login and get JWT token |
| | `/auth/signup` | Register a new user |
| **Products** | `/products/all` | Get all products |
| | `/products/add` | Add a new product |
| | `/products/{id}/product` | Get product by ID |
| | `/products/by/brand-and-name` | Search by brand and name |
| **Categories** | `/categories/all` | Get all categories |
| | `/categories/add` | Add a new category |
| **Cart** | `/carts/{id}/my-cart` | View user cart |
| **Cart Items** | `/cartItems/item/add` | Add item to cart |
| **Images** | `/images/upload` | Upload product images |
| **Users** | `/users/{id}/user` | Get user by ID (includes cart) |
| | `/users/add` | Create a new user |
| | `/users/{id}/update` | Update user details |
| | `/users/{id}/delete` | Delete user |
| **Orders** | `/orders/order?userId={id}` | Place an order |
| | `/orders/{id}/order` | Get order by ID |
| | `/orders/{userId}/order` | Get user orders |

### 🔐 Security & Authentication

This API uses **JWT (JSON Web Token)** for security.

1.  **Register**: Create an account using the `/auth/signup` endpoint.
2.  **Login**: Authenticate using `/auth/login` to receive a Bearer Token.
3.  **Access Protected Routes**: Include the token in the `Authorization` header of your requests.
    ```
    Authorization: Bearer <your_token>
    ```

## 🧪 Testing

You can test the API using:
1. **Swagger UI** (Recommended): Visual interface to test endpoints.
2. **HTTP Client**: Use the generated `api_tests.http` file in the project root.
3. **Postman**: Import the OpenAPI definition from `/v3/api-docs`.

## ⚙️ Setup and Run

1. **Clone the repository**
2. **Configure Database**: Update `src/main/resources/application.properties` with your MySQL credentials.
3. **Build and Run**:
   ```bash
   ./mvnw spring-boot:run
   ```

## 📝 License

This project is open source and available under the MIT License.

# 🏋️ FitCart — Sports & Fashion E-Commerce Platform

A fully functional, secure, and responsive e-commerce web application tailored for **sports and fashion apparel**. Built using a modern Java-based MVC architecture, FitCart provides a seamless shopping experience for customers and a robust admin dashboard for store management.

---

## ✨ Features

### 🛒 Customer Features
- **User Registration & Login** — Secure authentication with session management
- **Product Catalog** — Browse products with dynamic category filtering and search
- **Shopping Cart** — Database-backed persistent cart (items saved across sessions)
- **Wishlist** — Session-based wishlist for quick product bookmarking
- **Checkout & Orders** — Complete order processing with address capture and order tracking
- **User Profile** — View and manage account details

### 🔧 Admin Features
- **Admin Dashboard** — Centralized management portal
- **Product Management** — Add, update, and delete products with images
- **User Management** — View all registered customers
- **Order Fulfillment** — Track and update order statuses (Placed → Shipped → Delivered)

---

## 🛠️ Tech Stack

| Layer        | Technology                                      |
|--------------|--------------------------------------------------|
| **Frontend** | HTML5, CSS3 (Custom Responsive), JSP, JSTL       |
| **Backend**  | Java 21, Jakarta Servlets 6.0                     |
| **Database** | MySQL 8.0 (JDBC)                                  |
| **Server**   | Apache Tomcat 10+                                 |
| **Build**    | Apache Maven                                      |
| **IDE**      | Eclipse IDE                                        |

---

## 📁 Project Structure

```
FitCart/
├── pom.xml                          # Maven build configuration
├── create_tables.sql                # Database schema (additional tables)
├── database_dump.sql                # Full database dump
├── database_dump_utf8.sql           # Database dump (UTF-8 encoded)
├── FitCart_Project_Report.html       # Detailed project report
│
└── src/main/
    ├── java/com/fitcart/
    │   ├── controller/              # Servlets (request handlers)
    │   │   ├── HomeServlet.java
    │   │   ├── LoginServlet.java
    │   │   ├── RegisterServlet.java
    │   │   ├── CartServlet.java
    │   │   ├── CheckoutServlet.java
    │   │   ├── OrdersServlet.java
    │   │   ├── WishlistServlet.java
    │   │   ├── ProfileServlet.java
    │   │   ├── ProductDetailsServlet.java
    │   │   ├── AdminDashboardServlet.java
    │   │   ├── AdminProductsServlet.java
    │   │   ├── AdminAddProductServlet.java
    │   │   ├── AdminDeleteProductServlet.java
    │   │   ├── AdminOrdersServlet.java
    │   │   ├── AdminUpdateOrderServlet.java
    │   │   └── AdminUsersServlet.java
    │   │
    │   ├── dao/                     # Data Access Object interfaces
    │   │   └── impl/                # DAO implementations (JDBC queries)
    │   │
    │   ├── model/                   # Java model/entity classes
    │   │   ├── User.java
    │   │   ├── Product.java
    │   │   ├── Cart.java
    │   │   ├── CartItem.java
    │   │   ├── Category.java
    │   │   ├── Order.java
    │   │   ├── OrderItem.java
    │   │   ├── Review.java
    │   │   └── Address.java
    │   │
    │   └── util/                    # Utility classes
    │       ├── DBConnection.java    # Database connection manager
    │       ├── DBInit.java          # Database initializer
    │       └── TestSelectQueries.java
    │
    └── webapp/
        ├── index.html               # Landing page
        ├── assets/
        │   ├── css/                  # Stylesheets
        │   ├── images/               # Product images & banners
        │   └── videos/               # Banner video
        │
        ├── META-INF/
        └── WEB-INF/
            ├── web.xml               # Deployment descriptor
            ├── lib/                   # MySQL connector JAR
            └── view/                  # JSP pages
                ├── home.jsp
                ├── login.jsp
                ├── register.jsp
                ├── admin-dashboard.jsp
                ├── admin-products.jsp
                ├── admin-add-product.jsp
                ├── admin-orders.jsp
                ├── admin-users.jsp
                └── partials/         # Reusable JSP fragments
                    ├── navbar.jsp
                    └── footer.jsp
```

---

## 🗄️ Database Schema

The MySQL database (`FitCart`) contains the following tables:

| Table          | Description                                         |
|----------------|------------------------------------------------------|
| `users`        | User credentials, profile info, and roles (CUSTOMER/ADMIN) |
| `categories`   | Product category tags                                |
| `products`     | Product details, pricing, and image references       |
| `cart`         | Links users to products with quantities               |
| `addresses`    | User shipping addresses                               |
| `orders`       | Master order records (user, total, address, status)    |
| `order_items`  | Individual products within an order (historical ledger)|

---

## 🚀 Getting Started

### Prerequisites

- **Java JDK 21** or later
- **Apache Tomcat 10+**
- **MySQL 8.0+**
- **Apache Maven**
- **Eclipse IDE** (recommended) or any Java IDE

### Setup Instructions

#### 1. Clone the Repository
```bash
git clone https://github.com/<RohanBiradar564>/FitCart.git
cd FitCart
```

#### 2. Set Up the Database
```sql
-- Open MySQL and create the database
CREATE DATABASE FitCart;
USE FitCart;

-- Import the database dump
SOURCE database_dump.sql;
```
Or import via command line:
```bash
mysql -u root -p FitCart < database_dump.sql
```

#### 3. Configure Database Connection
Update the credentials in `src/main/java/com/fitcart/util/DBConnection.java` if your MySQL setup differs:
```java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/FitCart",
    "root",       // your MySQL username
    "root"        // your MySQL password
);
```

#### 4. Build & Deploy
```bash
# Build with Maven
mvn clean package

# Deploy the generated WAR file to Tomcat
# Copy target/FitCart.war to your Tomcat webapps/ directory
```

#### 5. Run the Application
- Start Apache Tomcat
- Open your browser and navigate to: `http://localhost:8080/FitCart`

---

## 🏗️ Architecture

FitCart follows the **Model-View-Controller (MVC)** design pattern:

```
┌─────────────┐     ┌──────────────┐     ┌─────────────┐
│    VIEW      │     │  CONTROLLER  │     │    MODEL     │
│   (JSP)      │◄────│  (Servlets)  │────►│  (DAO + DB)  │
│              │     │              │     │              │
│  home.jsp    │     │ HomeServlet  │     │ ProductDAO   │
│  cart.jsp    │     │ CartServlet  │     │ CartDAO      │
│  login.jsp   │     │ LoginServlet │     │ UserDAO      │
└─────────────┘     └──────────────┘     └─────────────┘
```

---

## 📸 Modules Overview

| Module                  | Description                                                |
|-------------------------|------------------------------------------------------------|
| **Authentication**       | Registration, login, logout with role-based access control |
| **Product Catalog**      | Dynamic product display with filtering and search          |
| **Shopping Cart**        | Persistent DB-backed cart with quantity management          |
| **Wishlist**             | Session-based temporary product bookmarking                |
| **Checkout & Orders**    | Address capture, order generation, cart-to-order transfer   |
| **Admin Dashboard**      | Product CRUD, user listing, order status management         |

---

## 📄 License

This project is created for educational purposes.

---

## 👤 Author

**Birad**

---

> ⭐ If you found this project helpful, please give it a star!

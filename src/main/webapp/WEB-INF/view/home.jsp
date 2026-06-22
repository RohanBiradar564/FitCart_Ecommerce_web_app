<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.fitcart.model.Product" %>
<%@ page import="com.fitcart.model.User" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home - FitCart</title>
<link rel="stylesheet" href="assets/css/home.css?v=8">
</head>
<body>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
%>
<div class="navbar">
    <a href="home" class="logo">FitCart</a>
    <div class="menu">
        <a href="home">Home</a>
        <a href="#">Products</a>
        <a href="cart">Cart</a>
        <% if(loggedUser != null) { %>
            <a href="logout">Logout</a>
            <% if("ADMIN".equals(loggedUser.getRole())) { %>
                <a href="admin">Admin Dashboard</a>
            <% } %>
        <% } else { %>
            <a href="login">Login</a>
            <a href="register">Register</a>
        <% } %>
    </div>
</div>

<div class="hero">
    <div class="hero-overlay"></div>
    <div class="hero-content">
        <h1>Welcome to FitCart</h1>
        <% if(loggedUser != null) { %>
            <h2>Hello, <%= loggedUser.getName() %>!</h2>
        <% } %>
        <p>Premium sports and fashion apparel</p>
    </div>
</div>

<div class="container">
    <div class="product-grid">
        <% 
            List<Product> products = (List<Product>) request.getAttribute("products");
            if (products != null) {
                for (Product product : products) {
        %>
            <div class="product-card">
                <img src="<%= product.getImageUrl() %>" alt="<%= product.getName() %>">
                <div class="product-info">
                    <h3><%= product.getName() %></h3>
                    <p class="desc"><%= product.getDescription() %></p>
                    <p class="price">₹<%= product.getPrice() %></p>
                    <div style="display: flex; gap: 10px; margin-top: 10px;">
                        <a href="cart?productId=<%= product.getId() %>" class="btn" style="flex: 1; text-align: center;">Add to Cart</a>
                        <a href="wishlist?name=<%= java.net.URLEncoder.encode(product.getName(), "UTF-8") %>&image=<%= java.net.URLEncoder.encode(product.getImageUrl(), "UTF-8") %>&price=<%= product.getPrice() %>" class="btn" style="flex: 1; text-align: center; background: #e53935;">Wishlist</a>
                    </div>
                </div>
            </div>
        <% 
                }
            }
        %>
    </div>
</div>
</body>
</html>

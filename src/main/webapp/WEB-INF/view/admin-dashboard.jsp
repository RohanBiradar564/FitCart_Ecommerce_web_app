<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.fitcart.model.User" %>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    if (loggedUser == null || !"ADMIN".equals(loggedUser.getRole())) {
        response.sendRedirect("login");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - FitCart</title>
    <link rel="stylesheet" href="assets/css/admin.css">
</head>
<body>

    <div class="sidebar">
        <div class="logo">FitCart Admin</div>
        <a href="admin" style="border-left: 4px solid #3498db; background: #34495e;">Dashboard</a>
        <a href="adminProducts">Products</a>
        <a href="adminAddProduct">Add Product</a>
        <a href="adminOrders">Orders</a>
        <a href="adminUsers">Users</a>
        <a href="home" class="logout">Storefront</a>
    </div>

    <div class="main-content">
        <div class="header">
            <h1>Dashboard Overview</h1>
        </div>

        <div class="cards">
            <div class="card">
                <h3>Total Products</h3>
                <div class="number">${totalProducts}</div>
            </div>
            <div class="card">
                <h3>Total Orders</h3>
                <div class="number">${totalOrders}</div>
            </div>
            <div class="card">
                <h3>Registered Users</h3>
                <div class="number">${totalUsers}</div>
            </div>
        </div>
    </div>

</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.fitcart.model.User" %>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    if (loggedUser == null || !"ADMIN".equals(loggedUser.getRole())) {
        response.sendRedirect("login");
        return;
    }
    List<User> users = (List<User>) request.getAttribute("users");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Users - FitCart</title>
    <link rel="stylesheet" href="assets/css/admin.css">
</head>
<body>

    <div class="sidebar">
        <div class="logo">FitCart Admin</div>
        <a href="admin">Dashboard</a>
        <a href="adminProducts">Products</a>
        <a href="adminAddProduct">Add Product</a>
        <a href="adminOrders">Orders</a>
        <a href="adminUsers" style="border-left: 4px solid #3498db; background: #34495e;">Users</a>
        <a href="home" class="logout">Storefront</a>
    </div>

    <div class="main-content">
        <div class="header">
            <h1>Customer Management</h1>
        </div>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>User ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Role</th>
                        <th>Registered Date</th>
                    </tr>
                </thead>
                <tbody>
                    <% if(users != null) { 
                        for(User u : users) { %>
                    <tr>
                        <td><%= u.getId() %></td>
                        <td><%= u.getName() %></td>
                        <td><%= u.getEmail() %></td>
                        <td>
                            <% if("ADMIN".equals(u.getRole())) { %>
                                <span style="background:#e74c3c; color:white; padding:3px 8px; border-radius:12px; font-size:12px;">ADMIN</span>
                            <% } else { %>
                                <span style="background:#2ecc71; color:white; padding:3px 8px; border-radius:12px; font-size:12px;">USER</span>
                            <% } %>
                        </td>
                        <td><%= u.getCreatedAt() %></td>
                    </tr>
                    <% } } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>

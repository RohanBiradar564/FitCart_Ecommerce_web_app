<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.fitcart.model.Product" %>
<%@ page import="com.fitcart.model.User" %>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    if (loggedUser == null || !"ADMIN".equals(loggedUser.getRole())) {
        response.sendRedirect("login");
        return;
    }
    List<Product> products = (List<Product>) request.getAttribute("products");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Products - FitCart</title>
    <link rel="stylesheet" href="assets/css/admin.css">
</head>
<body>

    <div class="sidebar">
        <div class="logo">FitCart Admin</div>
        <a href="admin">Dashboard</a>
        <a href="adminProducts" style="border-left: 4px solid #3498db; background: #34495e;">Products</a>
        <a href="adminAddProduct">Add Product</a>
        <a href="adminOrders">Orders</a>
        <a href="adminUsers">Users</a>
        <a href="home" class="logout">Storefront</a>
    </div>

    <div class="main-content">
        <div class="header">
            <h1>Product Management</h1>
            <a href="adminAddProduct" class="btn-primary">+ Add New Product</a>
        </div>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Image</th>
                        <th>Name</th>
                        <th>Price (₹)</th>
                        <th>Stock</th>
                        <th>Category</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% if(products != null) { 
                        for(Product p : products) { %>
                    <tr>
                        <td><%= p.getId() %></td>
                        <td><img src="<%= p.getImageUrl() %>" alt="Product"></td>
                        <td><%= p.getName() %></td>
                        <td><%= p.getPrice() %></td>
                        <td>
                            <% if(p.getStock() < 5) { %>
                                <span style="color:red; font-weight:bold;"><%= p.getStock() %> (Low)</span>
                            <% } else { %>
                                <%= p.getStock() %>
                            <% } %>
                        </td>
                        <td><%= p.getCategoryId() %></td>
                        <td>
                            <a href="adminDeleteProduct?id=<%= p.getId() %>" class="btn-danger" onclick="return confirm('Are you sure you want to delete this product?');">Delete</a>
                        </td>
                    </tr>
                    <% } } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>

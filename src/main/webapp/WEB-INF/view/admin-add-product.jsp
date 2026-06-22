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
<title>Admin - Add Product</title>
<link rel='stylesheet' href='assets/css/home.css'>
<style>
    .admin-container {
        padding: 50px;
        max-width: 600px;
        margin: 40px auto;
        background: white;
        border-radius: 12px;
        box-shadow: 0 4px 15px rgba(0,0,0,0.1);
    }
    .form-group {
        margin-bottom: 20px;
    }
    label {
        display: block;
        font-weight: bold;
        margin-bottom: 8px;
    }
    input[type="text"], input[type="number"], select, textarea, input[type="file"] {
        width: 100%;
        padding: 12px;
        border: 1px solid #ddd;
        border-radius: 8px;
        font-size: 16px;
    }
    .btn-submit {
        width: 100%;
        padding: 15px;
        background: #6a5acd;
        color: white;
        border: none;
        border-radius: 8px;
        font-size: 18px;
        font-weight: bold;
        cursor: pointer;
    }
    .message {
        color: green;
        font-weight: bold;
        text-align: center;
        margin-bottom: 20px;
    }
</style>
</head>
<body>

<div class='navbar'>
    <div class='logo'>FitCart Admin</div>
    <div class='menu'>
        <a href='home'>Back to Store</a>
        <a href='logout'>Logout</a>
    </div>
</div>

<div class="admin-container">
    <h2 style="text-align:center; color:#6a5acd; margin-bottom: 30px;">Add New Product</h2>
    
    <% if(request.getAttribute("message") != null) { %>
        <div class="message"><%= request.getAttribute("message") %></div>
    <% } %>

    <form action="adminAddProduct" method="POST" enctype="multipart/form-data">
        <div class="form-group">
            <label>Product Name</label>
            <input type="text" name="name" required placeholder="e.g. Nike Running Shoes">
        </div>
        
        <div class="form-group">
            <label>Description</label>
            <textarea name="description" rows="3" required placeholder="Enter product details"></textarea>
        </div>
        
        <div class="form-group">
            <label>Price (₹)</label>
            <input type="number" name="price" required placeholder="0.00">
        </div>
        
        <div class="form-group">
            <label>Stock Quantity</label>
            <input type="number" name="stock" required placeholder="e.g. 50">
        </div>
        
        <div class="form-group">
            <label>Category</label>
            <select name="categoryId" required>
                <option value="1">Men</option>
                <option value="2">Women</option>
                <option value="3">Footwear</option>
                <option value="4">Accessories</option>
            </select>
        </div>
        
        <div class="form-group">
            <label>Product Image (Physical Upload)</label>
            <input type="file" name="imageFile" accept="image/*" required>
        </div>
        
        <button type="submit" class="btn-submit">Upload Product</button>
    </form>
</div>

</body>
</html>

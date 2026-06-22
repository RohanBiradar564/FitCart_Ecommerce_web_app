<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.fitcart.model.Order" %>
<%@ page import="com.fitcart.model.User" %>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    if (loggedUser == null || !"ADMIN".equals(loggedUser.getRole())) {
        response.sendRedirect("login");
        return;
    }
    List<Order> orders = (List<Order>) request.getAttribute("orders");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Orders - FitCart</title>
    <link rel="stylesheet" href="assets/css/admin.css">
</head>
<body>

    <div class="sidebar">
        <div class="logo">FitCart Admin</div>
        <a href="admin">Dashboard</a>
        <a href="adminProducts">Products</a>
        <a href="adminAddProduct">Add Product</a>
        <a href="adminOrders" style="border-left: 4px solid #3498db; background: #34495e;">Orders</a>
        <a href="adminUsers">Users</a>
        <a href="home" class="logout">Storefront</a>
    </div>

    <div class="main-content">
        <div class="header">
            <h1>Order Fulfillment</h1>
        </div>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>Order ID</th>
                        <th>User ID</th>
                        <th>Total Amount</th>
                        <th>Date</th>
                        <th>Status</th>
                        <th>Update</th>
                    </tr>
                </thead>
                <tbody>
                    <% if(orders != null) { 
                        for(Order o : orders) { %>
                    <tr>
                        <td>#<%= o.getId() %></td>
                        <td>User <%= o.getUserId() %></td>
                        <td>₹ <%= o.getTotalAmount() %></td>
                        <td><%= o.getCreatedAt() %></td>
                        <td>
                            <form action="adminUpdateOrder" method="POST" style="display:flex; gap:10px;">
                                <input type="hidden" name="orderId" value="<%= o.getId() %>">
                                <select name="status" class="status-select">
                                    <option value="Pending" <%= "Pending".equals(o.getStatus()) ? "selected" : "" %>>Pending</option>
                                    <option value="Placed" <%= "Placed".equals(o.getStatus()) ? "selected" : "" %>>Placed</option>
                                    <option value="Shipped" <%= "Shipped".equals(o.getStatus()) ? "selected" : "" %>>Shipped</option>
                                    <option value="Delivered" <%= "Delivered".equals(o.getStatus()) ? "selected" : "" %>>Delivered</option>
                                </select>
                                <button type="submit" class="btn-primary" style="padding: 6px 12px; font-size:14px;">Save</button>
                            </form>
                        </td>
                        <td></td>
                    </tr>
                    <% } } %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>

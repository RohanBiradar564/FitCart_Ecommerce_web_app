package com.fitcart.controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.fitcart.dao.OrderDAO;
import com.fitcart.dao.ProductDAO;
import com.fitcart.dao.UserDAO;
import com.fitcart.dao.impl.OrderDAOImpl;
import com.fitcart.dao.impl.ProductDAOImpl;
import com.fitcart.dao.impl.UserDAOImpl;
import com.fitcart.model.Order;
import com.fitcart.model.Product;
import com.fitcart.model.User;

@WebServlet("/admin")
public class AdminDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null || !"ADMIN".equals(loggedUser.getRole())) {
            response.sendRedirect("login");
            return;
        }

        ProductDAO productDAO = new ProductDAOImpl();
        OrderDAO orderDAO = new OrderDAOImpl();
        UserDAO userDAO = new UserDAOImpl();

        List<Product> products = productDAO.getAllProducts();
        List<Order> orders = orderDAO.getAllOrders();
        List<User> users = userDAO.getAllUsers();

        request.setAttribute("totalProducts", products.size());
        request.setAttribute("totalOrders", orders.size());
        request.setAttribute("totalUsers", users.size());

        request.getRequestDispatcher("/WEB-INF/view/admin-dashboard.jsp").forward(request, response);
    }
}

package com.fitcart.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.fitcart.dao.OrderDAO;
import com.fitcart.dao.impl.OrderDAOImpl;
import com.fitcart.model.User;

@WebServlet("/adminUpdateOrder")
public class AdminUpdateOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null || !"ADMIN".equals(loggedUser.getRole())) {
            response.sendRedirect("login");
            return;
        }

        try {
            int orderId = Integer.parseInt(request.getParameter("orderId"));
            String status = request.getParameter("status");

            OrderDAO orderDAO = new OrderDAOImpl();
            orderDAO.updateOrderStatus(orderId, status);
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("adminOrders");
    }
}

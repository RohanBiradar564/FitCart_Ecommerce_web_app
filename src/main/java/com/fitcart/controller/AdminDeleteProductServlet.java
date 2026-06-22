package com.fitcart.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.fitcart.dao.ProductDAO;
import com.fitcart.dao.impl.ProductDAOImpl;
import com.fitcart.model.User;

@WebServlet("/adminDeleteProduct")
public class AdminDeleteProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null || !"ADMIN".equals(loggedUser.getRole())) {
            response.sendRedirect("login");
            return;
        }

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            ProductDAO productDAO = new ProductDAOImpl();
            productDAO.deleteProduct(id);
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("adminProducts");
    }
}

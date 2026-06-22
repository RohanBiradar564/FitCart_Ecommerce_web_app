package com.fitcart.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.fitcart.dao.impl.UserDAOImpl;
import com.fitcart.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        showLoginPage(request, response, "");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");

        String password = request.getParameter("password");

        System.out.println("EMAIL : " + email);

        System.out.println("PASSWORD : " + password);

        UserDAOImpl dao = new UserDAOImpl();

        User user = dao.loginUser(email, password);

        System.out.println("USER OBJECT : " + user);

        if(user != null) {

            System.out.println("LOGIN SUCCESS");

            HttpSession session =
                    request.getSession();

            session.setAttribute("loggedUser", user);

            if ("ADMIN".equals(user.getRole())) {
                response.sendRedirect("admin");
            } else {
                response.sendRedirect("home");
            }

        } else {

            System.out.println("LOGIN FAILED");

            showLoginPage(request, response,
                    "Invalid Email or Password");
        }
    }

    private void showLoginPage(HttpServletRequest request, HttpServletResponse response,
                               String error)
            throws ServletException, IOException {

        request.setAttribute("error", error);
        request.getRequestDispatcher("/WEB-INF/view/login.jsp").forward(request, response);
    }
}
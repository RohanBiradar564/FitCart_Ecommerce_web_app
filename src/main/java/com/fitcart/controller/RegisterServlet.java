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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        showRegisterPage(request, response, "");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");

        String email = request.getParameter("email");

        String password = request.getParameter("password");

        User user = new User();

        user.setName(name);

        user.setEmail(email);

        user.setPassword(password);

        UserDAOImpl dao = new UserDAOImpl();

        boolean status = dao.registerUser(user);

        if(status) {

            showRegisterPage(request, response,
            "Account Created Successfully!");
        }
        else {

            showRegisterPage(request, response,
            "Registration Failed!");
        }
    }

    private void showRegisterPage(HttpServletRequest request, HttpServletResponse response,
                                  String message)
            throws ServletException, IOException {

        request.setAttribute("message", message);
        request.getRequestDispatcher("/WEB-INF/view/register.jsp").forward(request, response);
    }
}
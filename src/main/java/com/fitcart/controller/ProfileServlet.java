package com.fitcart.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.fitcart.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        HttpSession session =
                request.getSession();

        User user =
                (User) session.getAttribute("loggedUser");

        if(user == null) {

            response.sendRedirect("login");

            return;
        }

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Profile</title>");

        out.println("<style>");

        out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:Arial;}");

        out.println("body{background:#f5f5f5;display:flex;justify-content:center;align-items:center;height:100vh;}");

        out.println(".profile-box{background:white;width:500px;padding:40px;border-radius:20px;box-shadow:0 4px 15px rgba(0,0,0,0.1);text-align:center;}");

        out.println(".avatar{width:120px;height:120px;background:#6c5ce7;color:white;border-radius:50%;display:flex;justify-content:center;align-items:center;font-size:50px;margin:auto;margin-bottom:20px;}");

        out.println("h1{margin-bottom:20px;}");

        out.println(".info{font-size:20px;margin-bottom:15px;color:#555;}");

        out.println(".btn{display:inline-block;margin-top:20px;padding:15px 30px;background:#6c5ce7;color:white;text-decoration:none;border-radius:10px;font-size:18px;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='profile-box'>");

        out.println("<div class='avatar'>");

        out.println(user.getName().substring(0,1));

        out.println("</div>");

        out.println("<h1>");
        out.println(user.getName());
        out.println("</h1>");

        out.println("<div class='info'>");
        out.println("Email : " + user.getEmail());
        out.println("</div>");

        out.println("<div class='info'>");
        out.println("Role : " + user.getRole());
        out.println("</div>");

        out.println("<a class='btn' href='home'>Back To Home</a>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }
}
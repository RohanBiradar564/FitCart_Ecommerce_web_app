package com.fitcart.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fitcart.dao.impl.ProductDAOImpl;
import com.fitcart.model.Product;
import com.fitcart.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");

        ProductDAOImpl dao = new ProductDAOImpl();

        String search = request.getParameter("search");
        if(search == null) {
            search = "";
        }

        String categoryId = request.getParameter("category");

        List<Product> products;
        if(categoryId != null && !categoryId.equals("")) {
            products = dao.getProductsByCategory(Integer.parseInt(categoryId));
        } else {
            products = dao.getAllProducts();
        }

        List<Product> filteredProducts = new ArrayList<>();
        for(Product p : products) {
            if(p.getName().toLowerCase().contains(search.toLowerCase())) {
                filteredProducts.add(p);
            }
        }

        request.setAttribute("products", filteredProducts);
        request.setAttribute("loggedUser", loggedUser);
        request.setAttribute("search", search);

        request.getRequestDispatcher("/WEB-INF/view/home.jsp").forward(request, response);
    }
}
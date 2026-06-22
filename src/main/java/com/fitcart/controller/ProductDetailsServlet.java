package com.fitcart.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.fitcart.dao.impl.ProductDAOImpl;
import com.fitcart.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product")
public class ProductDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        String idText =
                request.getParameter("id");

        int id =
                Integer.parseInt(idText);

        ProductDAOImpl dao =
                new ProductDAOImpl();

        Product p =
                dao.getProductById(id);

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Product Details</title>");

        out.println("<style>");

        out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:Arial;}");

        out.println("body{background:#f5f5f5;padding:50px;}");

        out.println(".container{background:white;border-radius:20px;padding:40px;display:flex;gap:50px;box-shadow:0 4px 15px rgba(0,0,0,0.1);}");

        out.println(".image-section img{width:450px;height:450px;object-fit:cover;border-radius:20px;}");

        out.println(".details{flex:1;}");

        out.println(".name{font-size:40px;font-weight:bold;margin-bottom:20px;}");

        out.println(".price{font-size:32px;color:#e53935;margin-bottom:20px;}");

        out.println(".desc{font-size:20px;color:#555;line-height:1.6;margin-bottom:20px;}");

        out.println(".stock{font-size:20px;color:green;margin-bottom:30px;}");

        out.println(".btn{display:inline-block;padding:15px 30px;background:#6c5ce7;color:white;text-decoration:none;border-radius:10px;font-size:18px;margin-right:15px;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");

        // IMAGE

        out.println("<div class='image-section'>");

        out.println("<img src='"
                + p.getImageUrl()
                + "'>");

        out.println("</div>");

        // DETAILS

        out.println("<div class='details'>");

        out.println("<div class='name'>"
                + p.getName()
                + "</div>");

        out.println("<div class='price'>₹ "
                + p.getPrice()
                + "</div>");

        out.println("<div class='desc'>"
                + p.getDescription()
                + "</div>");

        out.println("<div class='stock'>In Stock : "
                + p.getStock()
                + "</div>");

        // CART BUTTON

        out.println("<a class='btn' href='cart?name="
                + p.getName()
                + "&price="
                + p.getPrice()
                + "&image="
                + p.getImageUrl()
                + "'>Add To Cart</a>");

        // WISHLIST BUTTON

        out.println("<a class='btn' style='background:red;' href='wishlist?name="
                + p.getName()
                + "&price="
                + p.getPrice()
                + "&image="
                + p.getImageUrl()
                + "'>Wishlist</a>");

        out.println("</div>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }
}
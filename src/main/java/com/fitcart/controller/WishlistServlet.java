package com.fitcart.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.fitcart.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/wishlist")
public class WishlistServlet extends HttpServlet {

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

        List<CartItem> wishlist =
                (List<CartItem>)
                        session.getAttribute("wishlist");

        if(wishlist == null) {

            wishlist =
                    new ArrayList<CartItem>();
        }

        // ADD TO WISHLIST

        String name =
                request.getParameter("name");

        String image =
                request.getParameter("image");

        String priceText =
                request.getParameter("price");

        if(name != null &&
           image != null &&
           priceText != null) {

            boolean found = false;

            for(CartItem item : wishlist) {

                if(item.getName().equals(name)) {

                    found = true;

                    break;
                }
            }

            if(!found) {

                CartItem item =
                        new CartItem();

                item.setName(name);

                item.setImage(image);

                item.setPrice(
                        Double.parseDouble(priceText));

                item.setQuantity(1);

                wishlist.add(item);
            }
        }

        // REMOVE FROM WISHLIST

        String remove =
                request.getParameter("remove");

        if(remove != null) {

            for(int i = 0;
                i < wishlist.size();
                i++) {

                if(wishlist.get(i)
                        .getName()
                        .equals(remove)) {

                    wishlist.remove(i);

                    break;
                }
            }
        }

        session.setAttribute("wishlist",
                             wishlist);

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Wishlist</title>");

        out.println("<style>");

        out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:Arial;}");

        out.println("body{background:#f5f5f5;padding:40px;}");

        out.println("h1{margin-bottom:30px;}");

        out.println(".grid{display:grid;grid-template-columns:repeat(4,1fr);gap:30px;}");

        out.println(".card{background:white;border-radius:15px;overflow:hidden;box-shadow:0 4px 10px rgba(0,0,0,0.1);}");

        out.println(".card img{width:100%;height:250px;object-fit:cover;}");

        out.println(".info{padding:20px;}");

        out.println(".name{font-size:22px;margin-bottom:10px;}");

        out.println(".price{font-size:20px;color:#e53935;margin-bottom:15px;}");

        out.println(".btn{display:inline-block;padding:10px 18px;background:red;color:white;text-decoration:none;border-radius:8px;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<h1>My Wishlist ❤️</h1>");

        if(wishlist.size() > 0) {

            out.println("<div class='grid'>");

            for(CartItem item : wishlist) {

                out.println("<div class='card'>");

                out.println("<img src='"
                        + item.getImage()
                        + "'>");

                out.println("<div class='info'>");

                out.println("<div class='name'>"
                        + item.getName()
                        + "</div>");

                out.println("<div class='price'>₹ "
                        + item.getPrice()
                        + "</div>");

                out.println("<a class='btn' href='wishlist?remove="
                        + item.getName()
                        + "'>Remove</a>");

                out.println("</div>");

                out.println("</div>");
            }

            out.println("</div>");

        } else {

            out.println("<h2>Wishlist is Empty</h2>");
        }

        out.println("</body>");

        out.println("</html>");
    }
}
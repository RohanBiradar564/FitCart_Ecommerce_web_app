package com.fitcart.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.fitcart.dao.impl.CartDAOImpl;
import com.fitcart.dao.impl.ProductDAOImpl;
import com.fitcart.model.Cart;
import com.fitcart.model.Product;
import com.fitcart.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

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

        int userId =
                user.getId();

        CartDAOImpl cartDAO =
                new CartDAOImpl();

        ProductDAOImpl productDAO =
                new ProductDAOImpl();

        // ADD PRODUCT

        String productIdText =
                request.getParameter("productId");

        if(productIdText != null) {

            int productId =
                    Integer.parseInt(productIdText);

            Cart cart =
                    new Cart();

            cart.setUserId(userId);

            cart.setProductId(productId);

            cart.setQuantity(1);

            cartDAO.addToCart(cart);
        }

        // REMOVE PRODUCT

        String remove =
                request.getParameter("remove");

        if(remove != null) {

            cartDAO.removeFromCart(
                    userId,
                    Integer.parseInt(remove));
        }

        // INCREASE QUANTITY

        String increase =
                request.getParameter("increase");

        if(increase != null) {

            int productId =
                    Integer.parseInt(increase);

            List<Cart> cartList =
                    cartDAO.getCartByUserId(userId);

            for(Cart c : cartList) {

                if(c.getProductId() == productId) {

                    c.setQuantity(
                            c.getQuantity() + 1);

                    cartDAO.updateCartItem(c);
                }
            }
        }

        // DECREASE QUANTITY

        String decrease =
                request.getParameter("decrease");

        if(decrease != null) {

            int productId =
                    Integer.parseInt(decrease);

            List<Cart> cartList =
                    cartDAO.getCartByUserId(userId);

            for(Cart c : cartList) {

                if(c.getProductId() == productId) {

                    if(c.getQuantity() > 1) {

                        c.setQuantity(
                                c.getQuantity() - 1);

                        cartDAO.updateCartItem(c);
                    }
                }
            }
        }

        List<Cart> cartList =
                cartDAO.getCartByUserId(userId);

        double total = 0;

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Cart</title>");

        out.println("<style>");

        out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:Arial;}");

        out.println("body{background:#f5f5f5;padding:40px;}");

        out.println("h1{margin-bottom:30px;}");

        out.println(".cart-item{background:white;padding:20px;margin-bottom:20px;border-radius:15px;display:flex;align-items:center;gap:20px;box-shadow:0 4px 10px rgba(0,0,0,0.1);}");

        out.println(".cart-item img{width:120px;height:120px;object-fit:cover;border-radius:10px;}");

        out.println(".name{font-size:24px;font-weight:bold;margin-bottom:10px;}");

        out.println(".price{font-size:20px;color:#e53935;margin-bottom:10px;}");

        out.println(".qty{font-size:18px;margin-bottom:10px;}");

        out.println(".btn{padding:8px 14px;background:#6c5ce7;color:white;text-decoration:none;border-radius:6px;margin-right:10px;}");

        out.println(".remove-btn{background:red;}");

        out.println(".total{font-size:35px;margin-top:40px;font-weight:bold;}");

        out.println(".checkout-btn{display:inline-block;padding:15px 30px;background:#4caf50;color:white;text-decoration:none;border-radius:10px;margin-top:30px;font-size:18px;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<h1>Your Cart</h1>");

        if(cartList.size() > 0) {

            for(Cart c : cartList) {

                Product p =
                        productDAO.getProductById(
                                c.getProductId());

                double itemTotal =
                        p.getPrice()
                        * c.getQuantity();

                total += itemTotal;

                out.println("<div class='cart-item'>");

                out.println("<img src='"
                        + p.getImageUrl()
                        + "'>");

                out.println("<div>");

                out.println("<div class='name'>"
                        + p.getName()
                        + "</div>");

                out.println("<div class='price'>₹ "
                        + p.getPrice()
                        + "</div>");

                out.println("<div class='qty'>Quantity : "
                        + c.getQuantity()
                        + "</div>");

                out.println("<a class='btn' href='cart?increase="
                        + p.getId()
                        + "'>+</a>");

                out.println("<a class='btn' href='cart?decrease="
                        + p.getId()
                        + "'>-</a>");

                out.println("<a class='btn remove-btn' href='cart?remove="
                        + p.getId()
                        + "'>Remove</a>");

                out.println("</div>");

                out.println("</div>");
            }

            out.println("<div class='total'>");

            out.println("Total : ₹ " + total);

            out.println("</div>");

            out.println("<a class='checkout-btn' href='checkout'>Proceed To Checkout</a>");

        } else {

            out.println("<h2>Cart is Empty</h2>");
        }

        out.println("</body>");

        out.println("</html>");
    }
}
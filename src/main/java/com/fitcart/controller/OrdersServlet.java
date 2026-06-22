package com.fitcart.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.fitcart.dao.impl.OrderDAOImpl;
import com.fitcart.dao.impl.OrderItemDAOImpl;
import com.fitcart.dao.impl.ProductDAOImpl;
import com.fitcart.model.Order;
import com.fitcart.model.OrderItem;
import com.fitcart.model.Product;
import com.fitcart.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/orders")
public class OrdersServlet extends HttpServlet {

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

        OrderDAOImpl orderDAO =
                new OrderDAOImpl();

        OrderItemDAOImpl itemDAO =
                new OrderItemDAOImpl();

        ProductDAOImpl productDAO =
                new ProductDAOImpl();

        List<Order> orders =
                orderDAO.getOrdersByUserId(
                        user.getId());

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>My Orders</title>");

        out.println("<style>");

        out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:Arial;}");

        out.println("body{background:#f5f5f5;padding:40px;}");

        out.println("h1{margin-bottom:30px;}");

        out.println(".order-card{background:white;padding:30px;border-radius:20px;margin-bottom:40px;box-shadow:0 4px 15px rgba(0,0,0,0.1);}");

        out.println(".order-header{display:flex;justify-content:space-between;margin-bottom:20px;}");

        out.println(".status{color:green;font-weight:bold;font-size:18px;}");

        out.println(".item{display:flex;gap:20px;align-items:center;padding:20px 0;border-top:1px solid #ddd;}");

        out.println(".item img{width:100px;height:100px;object-fit:cover;border-radius:10px;}");

        out.println(".name{font-size:22px;font-weight:bold;}");

        out.println(".price{font-size:18px;color:#e53935;margin-top:10px;}");

        out.println(".qty{font-size:16px;margin-top:8px;}");

        out.println(".total{font-size:22px;font-weight:bold;margin-top:20px;text-align:right;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<h1>My Orders</h1>");

        if(orders.size() > 0) {

            for(Order order : orders) {

                out.println("<div class='order-card'>");

                out.println("<div class='order-header'>");

                out.println("<div>");

                out.println("<h2>Order #"
                        + order.getId()
                        + "</h2>");

                out.println("<p>"
                        + order.getCreatedAt()
                        + "</p>");

                out.println("</div>");

                out.println("<div class='status'>"
                        + order.getStatus()
                        + "</div>");

                out.println("</div>");

                List<OrderItem> items =
                        itemDAO.getItemsByOrderId(
                                order.getId());

                for(OrderItem item : items) {

                    Product p =
                            productDAO.getProductById(
                                    item.getProductId());

                    out.println("<div class='item'>");

                    out.println("<img src='"
                            + p.getImageUrl()
                            + "'>");

                    out.println("<div>");

                    out.println("<div class='name'>"
                            + p.getName()
                            + "</div>");

                    out.println("<div class='price'>₹ "
                            + item.getPrice()
                            + "</div>");

                    out.println("<div class='qty'>Quantity : "
                            + item.getQuantity()
                            + "</div>");

                    out.println("</div>");

                    out.println("</div>");
                }

                out.println("<div class='total'>");

                out.println("Total : ₹ "
                        + order.getTotalAmount());

                out.println("</div>");

                out.println("</div>");
            }

        } else {

            out.println("<h2>No Orders Yet</h2>");
        }

        out.println("</body>");

        out.println("</html>");
    }
}
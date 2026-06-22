package com.fitcart.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import com.fitcart.dao.impl.CartDAOImpl;
import com.fitcart.dao.impl.OrderDAOImpl;
import com.fitcart.dao.impl.ProductDAOImpl;
import com.fitcart.model.Cart;
import com.fitcart.model.Order;
import com.fitcart.model.Product;
import com.fitcart.model.User;
import com.fitcart.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        out.println("<!DOCTYPE html>");

        out.println("<html>");

        out.println("<head>");

        out.println("<title>Checkout</title>");

        out.println("<style>");

        out.println("body{font-family:Arial;background:#f5f5f5;padding:40px;}");

        out.println(".box{background:white;padding:40px;border-radius:15px;width:450px;margin:auto;box-shadow:0 4px 15px rgba(0,0,0,0.1);}");

        out.println("h1{text-align:center;margin-bottom:30px;}");

        out.println("input,textarea{width:100%;padding:12px;margin-bottom:20px;border:1px solid #ccc;border-radius:8px;}");

        out.println("button{padding:15px 25px;background:#6c5ce7;color:white;border:none;border-radius:8px;width:100%;font-size:18px;}");

        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='box'>");

        out.println("<h1>Checkout</h1>");

        out.println("<form method='post' action='checkout'>");

        out.println("<input type='text' name='city' placeholder='City' required>");

        out.println("<input type='text' name='pincode' placeholder='Pincode' required>");

        out.println("<textarea name='address' placeholder='Full Address' rows='5' required></textarea>");

        out.println("<button type='submit'>Place Order</button>");

        out.println("</form>");

        out.println("</div>");

        out.println("</body>");

        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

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

        String city =
                request.getParameter("city");

        String pincode =
                request.getParameter("pincode");

        String address =
                request.getParameter("address");

        CartDAOImpl cartDAO =
                new CartDAOImpl();

        ProductDAOImpl productDAO =
                new ProductDAOImpl();

        OrderDAOImpl orderDAO =
                new OrderDAOImpl();

        List<Cart> cartList =
                cartDAO.getCartByUserId(userId);

        double total = 0;

        for(Cart cart : cartList) {

            Product p =
                    productDAO.getProductById(
                            cart.getProductId());

            total +=
                    p.getPrice()
                    * cart.getQuantity();
        }

        int addressId = 0;

        try {

            Connection con =
                    DBConnection.getConnection();

            // INSERT ADDRESS

            String addressSql =
                    "INSERT INTO addresses(user_id,full_address,city,pincode) VALUES(?,?,?,?)";

            PreparedStatement addressPs =
                    con.prepareStatement(
                            addressSql,
                            PreparedStatement.RETURN_GENERATED_KEYS);

            addressPs.setInt(1,
                    userId);

            addressPs.setString(2,
                    address);

            addressPs.setString(3,
                    city);

            addressPs.setString(4,
                    pincode);

            addressPs.executeUpdate();

            var addressRs =
                    addressPs.getGeneratedKeys();

            if(addressRs.next()) {

                addressId =
                        addressRs.getInt(1);
            }

            // CREATE ORDER

            Order order =
                    new Order();

            order.setUserId(userId);

            order.setTotalAmount(total);

            order.setStatus("Placed");

            order.setAddressId(addressId);

            orderDAO.placeOrder(order);

            int orderId =
                    order.getId();

            // INSERT ORDER ITEMS

            String itemSql =
                    "INSERT INTO order_items(order_id,product_id,quantity,price) VALUES(?,?,?,?)";

            PreparedStatement itemPs =
                    con.prepareStatement(itemSql);

            for(Cart cart : cartList) {

                Product p =
                        productDAO.getProductById(
                                cart.getProductId());

                itemPs.setInt(1,
                        orderId);

                itemPs.setInt(2,
                        p.getId());

                itemPs.setInt(3,
                        cart.getQuantity());

                itemPs.setDouble(4,
                        p.getPrice());

                itemPs.executeUpdate();
            }

            // CLEAR CART

            cartDAO.clearCart(userId);

        } catch(Exception e) {

            e.printStackTrace();
        }

        response.sendRedirect("orders");
    }
}
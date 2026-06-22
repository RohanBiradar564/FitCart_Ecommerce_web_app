package com.fitcart.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import jakarta.servlet.http.HttpSession;

import com.fitcart.dao.ProductDAO;
import com.fitcart.dao.impl.ProductDAOImpl;
import com.fitcart.model.Product;
import com.fitcart.model.User;

@WebServlet("/adminAddProduct")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
                 maxFileSize = 1024 * 1024 * 10,      // 10MB
                 maxRequestSize = 1024 * 1024 * 50)   // 50MB
public class AdminAddProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    // Hardcoded workspace path to ensure images persist across Eclipse restarts
    private static final String WORKSPACE_UPLOAD_DIR = "C:/Users/birad/eclipse-workspace/FitCart/src/main/webapp/assets/images/products";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null || !"ADMIN".equals(loggedUser.getRole())) {
            response.sendRedirect("login");
            return;
        }
        
        request.getRequestDispatcher("/WEB-INF/view/admin-add-product.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");
        
        if (loggedUser == null || !"ADMIN".equals(loggedUser.getRole())) {
            response.sendRedirect("login");
            return;
        }

        try {
            // Get form data
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            double price = Double.parseDouble(request.getParameter("price"));
            int stock = Integer.parseInt(request.getParameter("stock"));
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));

            // Get physical file part
            Part filePart = request.getPart("imageFile");
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            
            // Generate a unique file name to avoid overwriting
            String uniqueFileName = UUID.randomUUID().toString() + "_" + fileName;

            // 1. Save to the persistent Workspace directory
            File workspaceUploadDir = new File(WORKSPACE_UPLOAD_DIR);
            if (!workspaceUploadDir.exists()) workspaceUploadDir.mkdirs();
            String workspaceFilePath = WORKSPACE_UPLOAD_DIR + File.separator + uniqueFileName;
            Files.copy(filePart.getInputStream(), Paths.get(workspaceFilePath), StandardCopyOption.REPLACE_EXISTING);

            // 2. Save to the temporary Tomcat Deploy directory (so it appears instantly without restart)
            String tomcatDeployPath = getServletContext().getRealPath("") + File.separator + "assets" + File.separator + "images" + File.separator + "products";
            File tomcatUploadDir = new File(tomcatDeployPath);
            if (!tomcatUploadDir.exists()) tomcatUploadDir.mkdirs();
            String tomcatFilePath = tomcatDeployPath + File.separator + uniqueFileName;
            Files.copy(filePart.getInputStream(), Paths.get(tomcatFilePath), StandardCopyOption.REPLACE_EXISTING);

            // Save product to database
            Product p = new Product();
            p.setName(name);
            p.setDescription(description);
            p.setPrice(price);
            p.setStock(stock);
            p.setCategoryId(categoryId);
            p.setImageUrl("assets/images/products/" + uniqueFileName); // Save relative path

            ProductDAO productDAO = new ProductDAOImpl();
            boolean success = productDAO.addProduct(p);

            if (success) {
                request.setAttribute("message", "Product and Image Uploaded Successfully!");
            } else {
                request.setAttribute("message", "Database Error: Failed to add product.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Error uploading file: " + e.getMessage());
        }

        request.getRequestDispatcher("/WEB-INF/view/admin-add-product.jsp").forward(request, response);
    }
}

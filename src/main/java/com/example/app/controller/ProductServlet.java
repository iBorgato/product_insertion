package com.example.app.controller;

import com.example.app.model.Product;
import com.example.app.model.ProductDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * ProductServlet acts as the Controller in MVC.
 * It receives HTTP requests, decides which action should happen,
 * calls the DAO layer when database work is needed, and forwards data to JSP pages.
 *
 * Assignment requirements represented here:
 * - Servlet: this class extends HttpServlet and overrides HTTP methods.
 * - MVC: this is the Controller layer.
 * - RESTful concepts: the same resource (/products) is manipulated with GET, POST and DELETE.
 */
public class ProductServlet extends HttpServlet {

    // The controller delegates persistence work to the DAO instead of writing SQL here.
    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // GET /products
        // In RESTful style, GET is used to read a resource or a collection of resources.
        // Here we use it to list every product and then show the result in a JSP view.
        if (isProductsCollectionRequest(request)) {
            listProducts(request, response);
            return;
        }

        // Any other GET path handled by this servlet is redirected back to the main collection.
        response.sendRedirect(request.getContextPath() + "/products");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // POST /products
        // In RESTful style, POST is used to create a new resource in the collection.
        if (!isProductsCollectionRequest(request)) {
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        // Ensures form data with Portuguese text is read correctly before validation.
        request.setCharacterEncoding("UTF-8");
        createProduct(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // DELETE /products/{id}
        // This is the route used by the list.jsp page when the user clicks "Excluir".
        if (!"/products".equals(request.getServletPath())) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        deleteProduct(request, response);
    }

    private void createProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        // The controller reads raw HTTP form fields from the request object.
        String name = readRequiredText(request, "name");
        String description = readRequiredText(request, "description");
        double price = parsePrice(request.getParameter("price"));

        // The Product object is the Model that carries data inside the application.
        Product product = new Product(name, price, description);

        try {
            // DAO call: persistence logic stays outside the servlet to preserve MVC separation.
            productDAO.insertProduct(product);

            // After creating the resource, redirect to the collection route so the user sees
            // the updated list and avoids duplicate form submission on page refresh.
            response.sendRedirect(request.getContextPath() + "/products");
        } catch (SQLException e) {
            throw new ServletException("Error inserting product", e);
        }
    }

    private void deleteProduct(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        // For DELETE requests the product id comes from the URL path, not from a form field.
        int id = extractProductId(request.getPathInfo());

        try {
            productDAO.deleteProduct(id);

            // 204 No Content is a common RESTful response when deletion succeeds
            // and the server has nothing else to return in the response body.
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        } catch (SQLException e) {
            throw new ServletException("Error deleting product", e);
        }
    }

    private void listProducts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // The DAO returns the database records already converted into Product objects.
            List<Product> products = productDAO.getAllProducts();

            // The controller exposes the list to the JSP using a request attribute.
            // This is a classic MVC handoff from Controller to View.
            request.setAttribute("products", products);

            // JSP is the View layer. It receives the prepared data and only renders HTML.
            request.getRequestDispatcher("/list.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Error listing products", e);
        }
    }

    private boolean isProductsCollectionRequest(HttpServletRequest request) {
        String pathInfo = request.getPathInfo();

        // Accepts /products and /products/ as the same collection endpoint.
        return "/products".equals(request.getServletPath())
            && (pathInfo == null || "/".equals(pathInfo));
    }

    private int extractProductId(String pathInfo) throws ServletException {
        // Valid RESTful delete URLs must look like /products/123.
        if (pathInfo == null || !pathInfo.matches("/\\d+")) {
            throw new ServletException("Invalid product path: " + pathInfo);
        }

        return Integer.parseInt(pathInfo.substring(1));
    }

    private String readRequiredText(HttpServletRequest request, String paramName) throws ServletException {
        String value = request.getParameter(paramName);

        // Simple server-side validation ensures required fields exist even if the client bypasses HTML validation.
        if (value == null || value.isBlank()) {
            throw new ServletException("Missing required field: " + paramName);
        }
        return value.trim();
    }

    private double parsePrice(String priceText) throws ServletException {
        if (priceText == null || priceText.isBlank()) {
            throw new ServletException("Missing required field: price");
        }

        // Accept both "10.50" and "10,50" to make local form input more forgiving.
        String normalized = priceText.trim().replace(',', '.');
        try {
            return Double.parseDouble(normalized);
        } catch (NumberFormatException e) {
            throw new ServletException("Invalid price value: " + priceText, e);
        }
    }
}

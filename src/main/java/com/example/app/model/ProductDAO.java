package com.example.app.model;

import com.example.app.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * ProductDAO is responsible for all database operations related to Product.
 *
 * Assignment requirements represented here:
 * - Java: JDBC code is written in Java.
 * - MVC: this class belongs to the Model layer because it handles data access.
 * - RESTful support: the servlet uses this DAO to persist the actions exposed by the /products resource.
 */
public class ProductDAO {

    public void insertProduct(Product product) throws SQLException {
        // SQL used by POST /products to create a new record in the database.
        String sql = "INSERT INTO products (name, price, description) VALUES (?, ?, ?)";

        // try-with-resources ensures Connection and PreparedStatement are always closed.
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // PreparedStatement protects the query and injects Java values into SQL placeholders.
            stmt.setString(1, product.getName());
            stmt.setDouble(2, product.getPrice());
            stmt.setString(3, product.getDescription());
            stmt.executeUpdate();
        }
    }

    public void deleteProduct(int id) throws SQLException {
        // SQL used by DELETE /products/{id}.
        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public List<Product> getAllProducts() throws SQLException {
        // SQL used by GET /products to retrieve the collection sorted by newest first.
        String sql = "SELECT id, name, price, description FROM products ORDER BY id DESC";
        List<Product> products = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Each row of the ResultSet is converted into a Product object.
            // This is where raw database records become Java model instances.
            while (rs.next()) {
                Product product = new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getString("description")
                );
                products.add(product);
            }
        }

        return products;
    }
}

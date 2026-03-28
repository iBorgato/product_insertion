package com.example.app.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection centralizes the JDBC configuration used by the project.
 *
 * Assignment requirements represented here:
 * - Java: database access is configured with standard Java classes.
 * - MVC support: this utility keeps infrastructure code out of the Controller and DAO logic.
 * - Maven/JDBC integration: the PostgreSQL driver configured in pom.xml is consumed here.
 */
public class DatabaseConnection {

    // Connection settings used by the DAO layer when opening PostgreSQL connections.
    private static final String JDBC_URL = "jdbc:postgresql://localhost:5432/aula";
    private static final String JDBC_USER = "postgres";
    private static final String JDBC_PASSWORD = "caio99";

    /**
     * Opens and returns a live JDBC connection.
     * The DAO calls this method every time it needs to talk to the database.
     */
    public static Connection getConnection() throws SQLException {
        // Explicitly loading the driver makes the JDBC dependency visible for study purposes.
        // In modern JDBC versions this is often automatic, but leaving it here helps show
        // where Maven's PostgreSQL driver is effectively used by the project.
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("PostgreSQL JDBC driver not found.", e);
        }

        // DriverManager uses the URL, user and password above to establish the connection.
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
    }

    // Utility class: no objects of this type need to be instantiated.
    private DatabaseConnection() {
    }
}

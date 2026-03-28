package com.example.app.model;

/**
 * Product is a simple JavaBean used by the application to represent one product.
 *
 * Assignment requirements represented here:
 * - Java: this is a plain Java class with attributes, constructors, getters and setters.
 * - MVC: this class is part of the Model layer because it carries business data.
 */
public class Product {

    // These fields mirror the columns stored in the database table "products".
    private int id;
    private String name;
    private double price;
    private String description;

    // Empty constructor keeps the class compatible with simple JavaBean conventions.
    public Product() {
    }

    // Constructor used when creating a product before it exists in the database.
    public Product(String name, double price, String description) {
        this.name = name;
        this.price = price;
        this.description = description;
    }

    // Constructor used when the product already has an id loaded from the database.
    public Product(int id, String name, double price, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

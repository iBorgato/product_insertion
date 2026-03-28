# Product Insertion

A Java web application for product registration, listing, and deletion built with Servlet, JSP, MVC, Maven, JDBC, and PostgreSQL.

This project was developed to demonstrate the core concepts requested in the assignment: Java programming, MVC architecture, Maven-based project structure, Servlet usage, RESTful routes, and JSP-based views.

## Overview

The application manages a simple product catalog. Users can:
- create products through a registration form
- view all saved products in a list
- delete products from the list

Although the business scope is intentionally simple, the internal structure follows the same concepts used in larger web applications: controller, model, data access layer, view layer, database integration, and resource-oriented HTTP routes.

## Main Concepts Demonstrated

### Java
The project logic is implemented with Java classes for controller, model, DAO, and database connection handling.

Main Java files:
- `src/main/java/com/example/app/controller/ProductServlet.java`
- `src/main/java/com/example/app/model/Product.java`
- `src/main/java/com/example/app/model/ProductDAO.java`
- `src/main/java/com/example/app/util/DatabaseConnection.java`

### MVC Architecture
The project is organized using the MVC pattern:
- Controller: `ProductServlet`
- Model: `Product` and `ProductDAO`
- View: `index.jsp`, `register.jsp`, and `list.jsp`

How MVC works here:
- the JSP pages render the interface
- the servlet receives HTTP requests and controls the application flow
- the DAO executes SQL and talks to PostgreSQL
- the model class represents the product entity inside the application

### Maven
The project uses Maven for dependency management, build configuration, and local execution.

Maven responsibilities in this project:
- compiling the Java code
- managing the PostgreSQL JDBC dependency
- managing the Servlet API dependency
- running the application locally through embedded Jetty
- packaging the application as a WAR file

Main Maven file:
- `pom.xml`

### Servlet
The servlet layer is implemented in:
- `src/main/java/com/example/app/controller/ProductServlet.java`

This servlet:
- handles `GET`, `POST`, and `DELETE` requests
- validates incoming request data
- calls the DAO layer
- redirects or forwards to JSP views

### REST / RESTful Concepts
The application uses resource-oriented routes based on the `products` resource.

Implemented routes:
- `GET /products` -> list all products
- `POST /products` -> create a new product
- `DELETE /products/{id}` -> delete a product by id

These routes are mapped in:
- `src/main/webapp/WEB-INF/web.xml`

### JSP
The user interface is rendered using JSP pages.

Main JSP files:
- `src/main/webapp/index.jsp`
- `src/main/webapp/register.jsp`
- `src/main/webapp/list.jsp`

JSP is used here as the view technology, responsible only for rendering HTML and displaying data prepared by the servlet.

## Project Structure

```text
src/
  main/
    java/
      com/example/app/
        controller/
          ProductServlet.java
        model/
          Product.java
          ProductDAO.java
        util/
          DatabaseConnection.java
    webapp/
      assets/
        styles.css
      WEB-INF/
        web.xml
      index.jsp
      register.jsp
      list.jsp
sql/
  schema.sql
pom.xml
RUN_LOCAL.md
README.md
```

## Request Flow

The application flow is intentionally straightforward:
1. the user opens a JSP page
2. the user submits a form or triggers an action
3. the servlet receives the HTTP request
4. the servlet validates the data and decides what to do
5. the DAO executes the database operation
6. the servlet redirects or forwards the result
7. the JSP renders the updated state

## Database

Default database configuration is defined in:
- `src/main/java/com/example/app/util/DatabaseConnection.java`

Current values:
- JDBC URL: `jdbc:postgresql://localhost:5432/aula`
- User: `postgres`
- Password: `caio99`

Database schema file:
- `sql/schema.sql`

The schema creates the `products` table and also attempts to migrate an older table named `items` to `products` if it already exists.

## Local Development

The project runs locally with embedded Jetty through Maven, so an external Tomcat installation is not required.

Quick start:

```powershell
cd "C:\Web college\java-web-a1"
mvn jetty:run
```

Open in the browser:

```text
http://localhost:8081/index.jsp
```

If port `8081` is already in use:

```powershell
mvn "-Djetty.port=8082" jetty:run
```

Then open:

```text
http://localhost:8082/index.jsp
```

For the full Windows setup guide, including PostgreSQL commands and troubleshooting notes, see:
- `RUN_LOCAL.md`

## Build

To compile and package the application:

```powershell
mvn clean package
```

This generates a WAR file in:
- `target/java-web-a1.war`

## Why This Project Matches The Assignment

This repository explicitly covers the requested course topics:
- Java programming through the application classes and business flow
- MVC through separation of controller, model, DAO, and JSP views
- Maven through dependency and build management in `pom.xml`
- Servlet through `ProductServlet`
- RESTful concepts through `/products` and `/products/{id}` routes
- JSP through the presentation layer in `src/main/webapp`

## Notes

This project is intentionally educational. The goal is not only to make the CRUD work, but also to keep the architecture clear enough for presentation, explanation, and evaluation.

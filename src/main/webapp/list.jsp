<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.app.model.Product" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8">
  <title>Lista de Produtos</title>

  <%--
    This JSP is the View responsible for showing the current collection of products.
    The Servlet Controller forwards to this page after executing GET /products.
  --%>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/styles.css">
</head>
<body>
  <div class="app-shell">
    <section class="card fade-in">
      <h2 class="section-title">Lista de produtos</h2>
      <p class="section-subtitle">Gerencie os itens cadastrados no cat&aacute;logo.</p>

      <%
        // The servlet places the collection in the request under the name "products".
        // JSP reads that attribute and uses it only to render the HTML table below.
        List<Product> products = (List<Product>) request.getAttribute("products");
      %>

      <% if (products == null || products.isEmpty()) { %>
        <%-- Empty state shown when GET /products returns no records yet. --%>
        <div class="stat-card empty-state">
          <strong>Nenhum produto ainda</strong>
          <span>Cadastre o primeiro produto para v&ecirc;-lo aqui.</span>
        </div>
      <% } else { %>
        <div class="table-wrap">
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Nome</th>
                <th>Pre&ccedil;o</th>
                <th>Descri&ccedil;&atilde;o</th>
                <th>A&ccedil;&atilde;o</th>
              </tr>
            </thead>
            <tbody>
              <%-- Each Product object becomes one row in the visual table. --%>
              <% for (Product product : products) { %>
                <tr>
                  <td><%= product.getId() %></td>
                  <td><%= product.getName() %></td>
                  <td><%= product.getPrice() %></td>
                  <td><%= product.getDescription() %></td>
                  <td>
                    <button class="delete-btn" type="button" onclick="deleteProduct(<%= product.getId() %>)">Excluir</button>
                  </td>
                </tr>
              <% } %>
            </tbody>
          </table>
        </div>
      <% } %>

      <div class="action-row">
        <a class="btn btn-primary" href="<%= request.getContextPath() %>/register.jsp">Cadastrar produto</a>
        <a class="btn btn-ghost" href="<%= request.getContextPath() %>/index.jsp">Voltar</a>
      </div>
    </section>
  </div>

  <script>
    // The delete button uses JavaScript to call the RESTful route DELETE /products/{id}.
    // This is one of the clearest places where the RESTful requirement appears in the UI.
    async function deleteProduct(id) {
      const shouldDelete = window.confirm('Deseja excluir este produto?');
      if (!shouldDelete) {
        return;
      }

      const response = await fetch('<%= request.getContextPath() %>/products/' + id, {
        method: 'DELETE'
      });

      // After the server confirms deletion, the page is reloaded so the table reflects the new state.
      if (response.ok) {
        window.location.reload();
      } else {
        window.alert('N&atilde;o foi poss&iacute;vel excluir o produto.');
      }
    }
  </script>
</body>
</html>

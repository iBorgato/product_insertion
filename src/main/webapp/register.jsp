<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8">
  <title>Cadastrar Produto</title>

  <%--
    This JSP is the cadastro screen required by the assignment.
    In MVC terms, this file is a View: it renders HTML and sends the form to the Servlet Controller.
  --%>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/styles.css">
</head>
<body>
  <div class="app-shell">
    <section class="card fade-in">
      <h2 class="section-title">Novo produto</h2>
      <p class="section-subtitle">Preencha os campos para manter sua lista organizada.</p>

      <%--
        The form submits to POST /products.
        That route is handled by ProductServlet, which validates the fields,
        creates a Product object, and asks ProductDAO to persist it.
      --%>
      <form method="post" action="<%= request.getContextPath() %>/products">
        <div class="form-grid">
          <label>
            Nome do produto
            <input type="text" name="name" placeholder="Ex: Mochila Aurora" required>
          </label>

          <label>
            Pre&ccedil;o
            <input type="number" step="0.01" name="price" placeholder="Ex: 199.90" required>
          </label>

          <label class="field-full">
            Descri&ccedil;&atilde;o
            <input type="text" name="description" placeholder="Ex: Imperme&aacute;vel, 25L, urbana" required>
          </label>
        </div>

        <%-- Navigation buttons keep the user inside the same MVC flow. --%>
        <div class="action-row">
          <button class="btn btn-primary" type="submit">Salvar produto</button>
          <a class="btn btn-ghost" href="<%= request.getContextPath() %>/products">Ver lista</a>
          <a class="btn btn-ghost" href="<%= request.getContextPath() %>/index.jsp">Voltar</a>
        </div>
      </form>
    </section>
  </div>
</body>
</html>

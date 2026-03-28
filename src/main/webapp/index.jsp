<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
  <meta charset="UTF-8">
  <title>Registro de Produtos</title>

  <%--
    This JSP is part of the View layer in MVC.
    It does not execute database logic or business rules.
    Its job is only to render the entry screen and link the user to the available actions.
  --%>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/styles.css">
</head>
<body>
  <div class="app-shell">
    <section class="card hero fade-in">
      <div>
        <h2>Atualize produtos sem esfor&ccedil;o.</h2>
        <p>
          Registre novos itens, revise seu cat&aacute;logo e mantenha tudo organizado com um fluxo
          moderno em Servlets + JSP.
        </p>

        <%-- Small visual badges highlight the concepts required by the assignment. --%>
        <div class="badge-row">
          <span class="badge">PostgreSQL pronto</span>
          <span class="badge">CRUD r&aacute;pido</span>
          <span class="badge">Fluxo MVC</span>
        </div>

        <%--
          These links send the user to the two main screens requested in the assignment:
          cadastro and visualização/exclusão.
        --%>
        <div class="action-row">
          <a class="btn btn-primary" href="<%= request.getContextPath() %>/register.jsp">Adicionar produto</a>
          <a class="btn btn-ghost" href="<%= request.getContextPath() %>/products">Ver lista</a>
        </div>
      </div>

      <%-- This right-side block is purely presentational and summarizes the product workflow. --%>
      <div class="stats">
        <div class="stat-card">
          <strong>1</strong>
          <span>Crie uma vez e reutilize o fluxo.</span>
        </div>
        <div class="stat-card">
          <strong>2</strong>
          <span>Revise suas &uacute;ltimas entradas.</span>
        </div>
        <div class="stat-card">
          <strong>3</strong>
          <span>Mantenha o cat&aacute;logo com confian&ccedil;a.</span>
        </div>
      </div>
    </section>
  </div>
</body>
</html>

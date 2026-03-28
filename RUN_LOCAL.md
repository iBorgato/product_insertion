# Executar Localmente (Windows)

Este projeto roda com **Jetty embutido via Maven**. Não precisa de Tomcat.

## Execução rápida
Se você já criou o banco antes, rode apenas:

```powershell
cd "C:\Web college\java-web-a1"
mvn jetty:run
```

Depois abra:

```text
http://localhost:8081/index.jsp
```

## Primeira execução

### 1. Conferir se o PostgreSQL está acessível
No `cmd`:

```cmd
where psql
```

Se não encontrar:

```cmd
set "PATH=C:\Program Files\PostgreSQL\18\bin;%PATH%"
where psql
```

Se sua versão for outra, troque `18` pela pasta correta.

### 2. Criar banco e carregar o schema

```cmd
createdb -U postgres aula
psql -U postgres -d aula -f "C:\Web college\java-web-a1\sql\schema.sql"
```

Observação:
- O `schema.sql` já tenta migrar automaticamente a tabela antiga `items` para `products`, caso ela exista.

Se quiser resetar tudo (apaga os dados):

```cmd
dropdb -U postgres aula
createdb -U postgres aula
psql -U postgres -d aula -f "C:\Web college\java-web-a1\sql\schema.sql"
```

### 3. Subir a aplicação
No PowerShell:

```powershell
cd "C:\Web college\java-web-a1"
mvn jetty:run
```

Na primeira vez o Maven pode demorar porque baixa dependências do Jetty.

## Porta alternativa
Se a porta `8081` estiver ocupada, rode:

```powershell
mvn "-Djetty.port=8082" jetty:run
```

E abra:

```text
http://localhost:8082/index.jsp
```

## Comportamento importante
- Mantenha a janela do `mvn jetty:run` aberta enquanto usa a aplicação.
- Para parar o servidor, use `Ctrl+C`.
- Se aparecer `Deseja finalizar o arquivo em lotes (S/N)?`, responda `N` para manter o Jetty rodando.
- Se a página abrir com versão antiga do CSS ou texto, use `Ctrl+F5` no navegador.

## Consultar o banco
Para ver os produtos cadastrados:

```cmd
psql -U postgres -d aula -c "SELECT id, name, price, description FROM products ORDER BY id DESC;"
```

Para procurar um produto específico:

```sql
SELECT * FROM products WHERE name = 'NOME_DO_PRODUTO';
```

## Solução de problemas
- `psql` não encontrado:
  use o comando de `set PATH=...` mostrado acima.
- Porta ocupada:
  rode `netstat -ano | findstr :8081` ou use `-Djetty.port=8082`.
- Página não abre:
  confirme se o terminal ainda está com o `mvn jetty:run` ativo.
- Erro de acentuação:
  reinicie o Jetty e depois faça `Ctrl+F5`.

## Resumo diário
Seu fluxo diário fica assim:

```powershell
cd "C:\Web college\java-web-a1"
mvn jetty:run
```

Depois abra `http://localhost:8081/index.jsp`.


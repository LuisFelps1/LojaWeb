package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String nome = request.getParameter("nome");
        double preco = Double.parseDouble(request.getParameter("preco"));
        int quantidade = Integer.parseInt(request.getParameter("quantidade"));

        String url = "jdbc:sqlserver://localhost:1433;databaseName=loja;encrypt=true;trustServerCertificate=true";

        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            Connection conn = DriverManager.getConnection(url, "loja_user", "123456");

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO produtos (nome, preco, quantidade) VALUES (?, ?, ?)"
            );

            ps.setString(1, nome);
            ps.setDouble(2, preco);
            ps.setInt(3, quantidade);

            ps.executeUpdate();

            ps.close();
            conn.close();

            response.getWriter().println("<h1>Produto cadastrado com sucesso!</h1>");
            response.getWriter().println("<a href='index.html'>Voltar</a>");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h1>Erro ao cadastrar</h1>");
            response.getWriter().println("<p>" + e.getMessage() + "</p>");
            response.getWriter().println("<a href='index.html'>Voltar</a>");
        }
    }
}
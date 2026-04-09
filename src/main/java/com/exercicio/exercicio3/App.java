package com.exercicio.exercicio3;

import static spark.Spark.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class App {
    public static void main(String[] args) {

        port(4567);

        // habilita HTML
        staticFiles.location("/public");

        // abre o formulário
        get("/", (req, res) -> {
            res.redirect("/index.html");
            return null;
        });

        // RECEBE dados do formulário
        post("/inserir", (req, res) -> {

            String nome = req.queryParams("nome");
            int idade = Integer.parseInt(req.queryParams("idade"));

            try {
                Connection conn = Conexao1.conectar();

                String sql = "INSERT INTO pessoa (nome, idade) VALUES (?, ?)";

                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, nome);
                stmt.setInt(2, idade);

                stmt.execute();

            } catch (Exception e) {
                e.printStackTrace();
            }

            return "Salvo com sucesso!";
        });
    }
}
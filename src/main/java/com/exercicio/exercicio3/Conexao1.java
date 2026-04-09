package com.exercicio.exercicio3;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao1 {

    public static Connection conectar() {

        try {
            String url = "jdbc:postgresql://localhost:5432/exercicio2";
            String usuario = "postgres";
            String senha = "0912";

            return DriverManager.getConnection(url, usuario, senha);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
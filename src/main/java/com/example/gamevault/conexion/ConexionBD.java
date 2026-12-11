package com.example.gamevault.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/gamevault";
    private static final String USUARIO = "root";
    private static final String CLAVE = System.getenv("GAMEVAULT_DB_PASSWORD");

    private ConexionBD() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

}


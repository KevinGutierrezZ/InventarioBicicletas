package cl.duoc.bicicletas.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";

    public static Connection obtenerConexion() throws SQLException {

        String usuario = System.getenv("ORACLE_USER");
        String password = System.getenv("ORACLE_PASSWORD");

        if (usuario == null || password == null) {
            throw new SQLException(
                    "Faltan las variables de entorno ORACLE_USER y ORACLE_PASSWORD."
            );
        }

        return DriverManager.getConnection(URL, usuario, password);
    }
}
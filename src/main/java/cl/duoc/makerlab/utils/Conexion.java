package cl.duoc.makerlab.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private Connection cone;

    // Constructor vacio:
    public Conexion() throws SQLException {
        try{
            String url = "jdbc:mysql://localhost:3306/Makerlab";
            String user = "root";
            String password = "";
            cone = DriverManager.getConnection(url, user, password);
        }catch(Exception ex){
            System.err.println(ex.getMessage());
        }
    }

    // Getter:
    public Connection getCone() {
        return cone;
    }
}

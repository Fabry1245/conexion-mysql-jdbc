package com.mycompany.conexionmysql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConexionMySQL {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/universidad";
        String user = "root";
        String password = "********";

        try {
            Connection conexion = DriverManager.getConnection(url, user, password);
            System.out.println("Conexión exitosa a MySQL");

            Statement stmt = conexion.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM estudiantes");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " - " +
                        rs.getString("nombre") + " - " +
                        rs.getString("carrera") + " - " +
                        rs.getInt("ciclo")
                );
            }

            conexion.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

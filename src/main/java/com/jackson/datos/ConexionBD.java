/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jackson.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:sqlserver://IBANNY-GOD:1433;"
            + "databaseName=BD_Biblioteca;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    public static Connection obtenerConexion() throws SQLException {

        Connection conexion = DriverManager.getConnection(URL);

        System.out.println("Conexion establecida correctamente");

        return conexion;
    }
}
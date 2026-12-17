/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jackson.datos;

import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author User
 */
public class PruebaConexion {
    public static void main(String[] args) throws SQLException {
    Connection cn = ConexionBD.obtenerConexion();

    if (cn != null) {
        System.out.println("Conexion exitosa");
        
            try {
                cn.close();
                System.out.println("conexion cerrada correctamente");
            }
            catch (SQLException e){
                System.err.println("Error al ejecutar la consulta: "+e.getMessage());
            }
        }
        else{
            System.err.println("no se pudo establecer la conexion con MySQL");
        }
    }
}

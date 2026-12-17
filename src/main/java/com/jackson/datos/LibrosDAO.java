/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jackson.datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import com.jackson.entidades.Libro;

/**
 *
 * @author User
 */
public class LibrosDAO {
    
    public String obtenerSiguienteCodigo() throws SQLException {

    String sql = "SELECT ISNULL(MAX(idLibro), 0) + 1 FROM Libro";
    String nuevoCodigo;

        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            nuevoCodigo = String.format("L%04d", rs.getInt(1));
        }

        return nuevoCodigo;
    }
    
    // Metodo guardar
    public boolean guardar(Libro libro) throws SQLException {

        String sql = "INSERT INTO Libro "
                + "(titulo, autor, descripcion, categoria) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor().getNombreApelli());
            ps.setString(3, libro.getCategoria().getDescripcion());
            ps.setString(4, libro.getCategoria().getNombre());

            return ps.executeUpdate() > 0;
        }
        
    }


}

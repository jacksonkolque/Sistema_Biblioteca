
package com.jackson.servicio;

import com.jackson.entidades.Libro;
import com.jackson.datos.LibrosDAO;
import java.sql.SQLException;

public class bibliotecaServicio {

    private LibrosDAO dao = new LibrosDAO();

    // Metodo guardar
    public boolean guardar(Libro libro) throws SQLException {

        if (libro == null) {
            throw new IllegalArgumentException(
                    "El libro no puede ser nulo.");
        }

        // Validar titulo
        if (libro.getTitulo() == null
                || libro.getTitulo().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Ingrese el titulo del libro.");
        }

        // Validar autor
        if (libro.getAutor() == null) {
            throw new IllegalArgumentException(
                    "Ingrese el autor del libro.");
        }

        if (libro.getAutor().getNombreApelli() == null
                || libro.getAutor().getNombreApelli().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Ingrese el nombre y apellido del autor.");
        }

        // Validar categoria
        if (libro.getCategoria() == null) {
            throw new IllegalArgumentException(
                    "Ingrese la categoria del libro.");
        }

        if (libro.getCategoria().getNombre() == null
                || libro.getCategoria().getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Ingrese el nombre de la categoria.");
        }

        if (libro.getCategoria().getDescripcion() == null
                || libro.getCategoria().getDescripcion().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Ingrese la descripcion.");
        }

        // Limpiar espacios innecesarios

        libro.setTitulo(
                libro.getTitulo().trim());

        libro.getAutor().setNombreApelli(
                libro.getAutor().getNombreApelli().trim());

        libro.getCategoria().setNombre(
                libro.getCategoria().getNombre().trim());

        libro.getCategoria().setDescripcion(
                libro.getCategoria().getDescripcion().trim());

        // Llamada al DAO

        return dao.guardar(libro);
    }
    
    // Metodo obtener siguiente codigo
    public String obtenerSiguienteCodigo() throws SQLException {

        return dao.obtenerSiguienteCodigo();
    }
}

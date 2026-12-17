package com.jackson.entidades;


public class Categoria {
    private int idCategoria;
    private String nombre;
    private String descripcion;
    
    public Categoria(int idCategoria, String nombre, String descripcion){
        this.idCategoria=idCategoria;
        this.descripcion=descripcion;
        this.nombre=nombre;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    

    @Override
    public String toString() {
        return nombre; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
}

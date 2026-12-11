
package com.jackson.entidades;


public class Autor {
    private int idautor;
    private String nombre;
    private String apellido;
    private String nacionalidad;
    
    public Autor (int idAutor,String nombre,String apellido,String nacionalidad){
        this.idautor=idAutor;
        this.nombre=nombre;
        this.apellido=apellido;
        this.nacionalidad=nacionalidad;
    }

    public int getIdautor() {
        return idautor;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    @Override
    public String toString() {
        return nombre+""+apellido; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
}

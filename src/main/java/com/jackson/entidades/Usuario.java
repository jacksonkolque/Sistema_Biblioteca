package com.jackson.entidades;


public class Usuario {
    private int idUsuario;
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;
    
    public Usuario (int idUsuario, String nombre,   String apellido, String dni, String telefono){
        this.apellido=apellido;
        this.dni=dni;
        this.idUsuario=idUsuario;
        this.nombre=nombre;
        this.telefono=telefono;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return nombre+""+apellido; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
}

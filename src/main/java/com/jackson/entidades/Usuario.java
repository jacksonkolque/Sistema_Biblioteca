package com.jackson.entidades;


public class Usuario {
    private int idUsuario;
    private String nombreApelli;
    private String dni;
    private String telefono;
    
    public Usuario (int idUsuario, String nombreApelli, String dni, String telefono){
        this.dni=dni;
        this.idUsuario=idUsuario;
        this.nombreApelli=nombreApelli;
        this.telefono=telefono;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombreApelli() {
        return nombreApelli;
    }


    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }
    
    
}

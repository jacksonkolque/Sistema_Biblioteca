package com.jackson.entidades;


public class Autor {
    private int idautor;
    private String nombreApelli;
    private String nacionalidad;
    
    public Autor (int idAutor,String nombreApelli,String nacionalidad){
        this.idautor=idAutor;
        this.nombreApelli=nombreApelli;
        this.nacionalidad=nacionalidad;
    }

    public int getIdautor() {
        return idautor;
    }

    public String getNombreApelli() {
        return nombreApelli;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setIdautor(int idautor) {
        this.idautor = idautor;
    }

    public void setNombreApelli(String nombreApelli) {
        this.nombreApelli = nombreApelli;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }
    
    
}

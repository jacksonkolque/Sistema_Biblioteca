/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jackson.entidades;

/**
 *
 * @author User
 */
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

    @Override
    public String toString() {
        return nombre; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jackson.entidades;

/**
 *
 * @author User
 */
public class Libro {
    private int idLibro;
    private String titulo;
    private Autor autor;
    private Categoria categoria;
    private int stock;
    
    public Libro (int idLibro, String titulo, int stock, Autor autor, Categoria categoria){
        this.idLibro=idLibro;
        this.stock=stock;
        this.titulo=titulo;
        this.autor=autor;
        this.categoria=categoria;
    }

    public Autor getAutor() {
        return autor;
    }

    public Categoria getCategoria() {
        return categoria;
    }
    
    public int getIdLibro() {
        return idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return titulo; // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
}

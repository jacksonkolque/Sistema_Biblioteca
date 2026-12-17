package com.jackson.entidades;

public class Libro {
    private int idLibro;
    private String titulo;
    private Autor autor;  //ejemplo: Libro libro1= new Libro(1,"nombre",autor1,....)
    private Categoria categoria;//System.out.println(libro1.getAutor().getNombre());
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

    public void setTitulo(String titulo) {
        this.titulo = titulo;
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

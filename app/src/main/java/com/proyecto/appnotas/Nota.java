package com.proyecto.appnotas;

public class Nota {

    // Atributos de una nota
    private int id;
    private String titulo;
    private String contenido;

    // Constructor
    public Nota(int id, String titulo, String contenido) {
        this.id = id;
        this.titulo = titulo;
        this.contenido = contenido;
    }

    // Métodos para obtener los datos
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getContenido() { return contenido; }
}
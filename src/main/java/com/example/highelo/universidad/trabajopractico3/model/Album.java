package com.example.highelo.universidad.trabajopractico3.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Album {
    private String id;
    private String titulo;
    private Artista artista;
    private Productora productora;
    private LocalDate fechaLanzamiento;
    @JsonIgnore
    private List<Cancion> canciones;

    public Album() {
        this.id = UUID.randomUUID().toString();
        this.canciones = new ArrayList<>();
    }

    public Album(String titulo, Artista artista, Productora productora, LocalDate fechaLanzamiento) {
        this();
        this.titulo = titulo;
        this.artista = artista;
        this.productora = productora;
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Artista getArtista() { return artista; }
    public void setArtista(Artista artista) { this.artista = artista; }
    public Productora getProductora() { return productora; }
    public void setProductora(Productora productora) { this.productora = productora; }
    public LocalDate getFechaLanzamiento() { return fechaLanzamiento; }
    public void setFechaLanzamiento(LocalDate fechaLanzamiento) { this.fechaLanzamiento = fechaLanzamiento; }
    public List<Cancion> getCanciones() { return canciones; }

    public void agregarCancion(Cancion cancion) {
        this.canciones.add(cancion);
    }
}

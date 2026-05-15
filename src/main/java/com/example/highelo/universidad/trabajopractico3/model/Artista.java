package com.example.highelo.universidad.trabajopractico3.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Artista {
    private String id;
    private String nombre;
    private Productora productora;
    @JsonIgnore
    private List<Album> albumes;

    public Artista() {
        this.id = UUID.randomUUID().toString();
        this.albumes = new ArrayList<>();
    }

    public Artista(String nombre, Productora productora) {
        this();
        this.nombre = nombre;
        this.productora = productora;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Productora getProductora() { return productora; }
    public void setProductora(Productora productora) { this.productora = productora; }
    public List<Album> getAlbumes() { return albumes; }

    public void agregarAlbum(Album album) {
        this.albumes.add(album);
    }
}

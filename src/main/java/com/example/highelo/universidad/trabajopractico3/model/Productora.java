package com.example.highelo.universidad.trabajopractico3.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Productora {
    private String id;
    private String nombre;
    @JsonIgnore
    private List<Artista> artistas;
    @JsonIgnore
    private List<Album> albumes;

    public Productora() {
        this.id = UUID.randomUUID().toString();
        this.artistas = new ArrayList<>();
        this.albumes = new ArrayList<>();
    }

    public Productora(String nombre) {
        this();
        this.nombre = nombre;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Artista> getArtistas() { return artistas; }
    public List<Album> getAlbumes() { return albumes; }

    public void agregarArtista(Artista artista) {
        this.artistas.add(artista);
    }

    public void agregarAlbum(Album album) {
        this.albumes.add(album);
    }
}

package com.example.highelo.universidad.trabajopractico3.model;
import java.time.LocalDate;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

public class Cancion implements Comparable<Cancion> {
    private String id;
    private String titulo;
    private Artista artista;
    private Album album;
    private Productora productora;
    private Genero genero;
    private int duracionSegundos;
    private AtomicInteger reproducciones;
    private double rating;
    private LocalDate fechaLanzamiento;

    public Cancion() {
        this.id = UUID.randomUUID().toString();
        this.reproducciones = new AtomicInteger(0);
    }

    public Cancion(String titulo, Artista artista, Album album, Productora productora,
                   Genero genero, int duracionSegundos, double rating, LocalDate fechaLanzamiento) {
        this();
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.productora = productora;
        this.genero = genero;
        this.duracionSegundos = duracionSegundos;
        this.rating = rating;
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Artista getArtista() { return artista; }
    public void setArtista(Artista artista) { this.artista = artista; }
    public Album getAlbum() { return album; }
    public void setAlbum(Album album) { this.album = album; }
    public Productora getProductora() { return productora; }
    public void setProductora(Productora productora) { this.productora = productora; }
    public Genero getGenero() { return genero; }
    public void setGenero(Genero genero) { this.genero = genero; }
    public int getDuracionSegundos() { return duracionSegundos; }
    public void setDuracionSegundos(int duracionSegundos) { this.duracionSegundos = duracionSegundos; }
    public AtomicInteger getReproducciones() { return reproducciones; }
    public int getTotalReproducciones() { return reproducciones.get(); }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    public LocalDate getFechaLanzamiento() { return fechaLanzamiento; }
    public void setFechaLanzamiento(LocalDate fechaLanzamiento) { this.fechaLanzamiento = fechaLanzamiento; }

    public void reproducir() {
        reproducciones.incrementAndGet();
    }

    @Override
    public int compareTo(Cancion otra) {
        return this.titulo.compareToIgnoreCase(otra.titulo);
    }
}
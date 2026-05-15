package com.example.highelo.universidad.trabajopractico3.services;

import com.example.highelo.universidad.trabajopractico3.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CatalogoService {
    private final List<Cancion> canciones = new ArrayList<>();
    private final List<Artista> artistas = new ArrayList<>();
    private final List<Album> albumes = new ArrayList<>();
    private final List<Productora> productoras = new ArrayList<>();

    public List<Cancion> getCanciones() { return canciones; }
    public List<Artista> getArtistas() { return artistas; }
    public List<Album> getAlbumes() { return albumes; }
    public List<Productora> getProductoras() { return productoras; }

    public void agregarCancion(Cancion cancion) { canciones.add(cancion); }
    public void agregarArtista(Artista artista) { artistas.add(artista); }
    public void agregarAlbum(Album album) { albumes.add(album); }
    public void agregarProductora(Productora productora) { productoras.add(productora); }
}

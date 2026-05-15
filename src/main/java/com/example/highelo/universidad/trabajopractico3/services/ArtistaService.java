package com.example.highelo.universidad.trabajopractico3.services;

import com.example.highelo.universidad.trabajopractico3.model.Artista;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistaService {
    private final CatalogoService catalogoService;

    public ArtistaService(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    public List<Artista> listar(Integer page, Integer size) {
        List<Artista> lista = catalogoService.getArtistas();
        if (page == null || size == null) return lista;
        int from = page * size;
        int to = Math.min(from + size, lista.size());
        if (from >= lista.size()) return List.of();
        return lista.subList(from, to);
    }

    public Optional<Artista> buscarPorId(String id) {
        return catalogoService.getArtistas().stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    public List<Artista> buscarPorNombre(String nombre) {
        return catalogoService.getArtistas().stream()
                .filter(a -> a.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .toList();
    }
}
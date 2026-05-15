package com.example.highelo.universidad.trabajopractico3.services;

import com.example.highelo.universidad.trabajopractico3.model.Album;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlbumService {
    private final CatalogoService catalogoService;

    public AlbumService(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    public List<Album> listar(Integer page, Integer size) {
        List<Album> lista = catalogoService.getAlbumes();
        if (page == null || size == null) return lista;
        int from = page * size;
        int to = Math.min(from + size, lista.size());
        if (from >= lista.size()) return List.of();
        return lista.subList(from, to);
    }

    public Optional<Album> buscarPorId(String id) {
        return catalogoService.getAlbumes().stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    public List<Album> buscarPorNombre(String nombre) {
        return catalogoService.getAlbumes().stream()
                .filter(a -> a.getTitulo().toLowerCase().contains(nombre.toLowerCase()))
                .toList();
    }
}
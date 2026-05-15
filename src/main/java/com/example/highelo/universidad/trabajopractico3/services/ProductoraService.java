package com.example.highelo.universidad.trabajopractico3.services;

import com.example.highelo.universidad.trabajopractico3.model.Productora;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoraService {
    private final CatalogoService catalogoService;

    public ProductoraService(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    public List<Productora> listar(Integer page, Integer size) {
        List<Productora> lista = catalogoService.getProductoras();
        if (page == null || size == null) return lista;
        int from = page * size;
        int to = Math.min(from + size, lista.size());
        if (from >= lista.size()) return List.of();
        return lista.subList(from, to);
    }

    public Optional<Productora> buscarPorId(String id) {
        return catalogoService.getProductoras().stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public List<Productora> buscarPorNombre(String nombre) {
        return catalogoService.getProductoras().stream()
                .filter(p -> p.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .toList();
    }
}
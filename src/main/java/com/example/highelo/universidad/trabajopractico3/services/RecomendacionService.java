package com.example.highelo.universidad.trabajopractico3.services;

import com.example.highelo.universidad.trabajopractico3.model.Cancion;
import com.example.highelo.universidad.trabajopractico3.strategy.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecomendacionService {
    private final CatalogoService catalogoService;

    public RecomendacionService(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    public List<Cancion> recomendarPorGenero(Cancion base) {
        return new RecomendacionPorGenero().recomendar(catalogoService.getCanciones(), base);
    }

    public List<Cancion> recomendarPorPopularidad(Cancion base) {
        return new RecomendacionPorPopularidad().recomendar(catalogoService.getCanciones(), base);
    }

    public List<Cancion> recomendarDescubrimiento(Cancion base) {
        return new RecomendacionDescubrimiento().recomendar(catalogoService.getCanciones(), base);
    }
}
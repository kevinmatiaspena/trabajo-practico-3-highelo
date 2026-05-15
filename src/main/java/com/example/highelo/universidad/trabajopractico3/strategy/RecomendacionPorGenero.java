package com.example.highelo.universidad.trabajopractico3.strategy;

import com.example.highelo.universidad.trabajopractico3.model.Cancion;

import java.util.Comparator;
import java.util.List;

public class RecomendacionPorGenero implements EstrategiaRecomendacion {
    @Override
    public List<Cancion> recomendar(List<Cancion> catalogo, Cancion base) {
        return catalogo.stream()
                .filter(c -> !c.getId().equals(base.getId()))
                .filter(c -> c.getGenero().equals(base.getGenero()))
                .sorted(Comparator.comparing(Cancion::getRating).reversed())
                .limit(5)
                .toList();
    }
}
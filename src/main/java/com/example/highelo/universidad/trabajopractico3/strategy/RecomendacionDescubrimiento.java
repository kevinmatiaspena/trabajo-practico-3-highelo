package com.example.highelo.universidad.trabajopractico3.strategy;
import com.example.highelo.universidad.trabajopractico3.model.Cancion;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

public class RecomendacionDescubrimiento implements EstrategiaRecomendacion {
    @Override
    public List<Cancion> recomendar(List<Cancion> catalogo, Cancion base) {
        LocalDate haceDosAnios = LocalDate.now().minusYears(2);

        return catalogo.stream()
                .filter(c -> !c.getId().equals(base.getId()))
                .filter(c -> c.getTotalReproducciones() < 1000)
                .filter(c -> c.getFechaLanzamiento().isAfter(haceDosAnios))
                .filter(c -> !c.getGenero().equals(base.getGenero()))
                .sorted(Comparator.comparing(Cancion::getFechaLanzamiento).reversed())
                .limit(5)
                .toList();
    }
}
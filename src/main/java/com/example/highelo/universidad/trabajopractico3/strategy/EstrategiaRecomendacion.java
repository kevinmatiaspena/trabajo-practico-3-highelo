package com.example.highelo.universidad.trabajopractico3.strategy;

import com.example.highelo.universidad.trabajopractico3.model.Cancion;
import java.util.List;

public interface EstrategiaRecomendacion {
    List<Cancion> recomendar(List<Cancion> catalogo, Cancion base);
}
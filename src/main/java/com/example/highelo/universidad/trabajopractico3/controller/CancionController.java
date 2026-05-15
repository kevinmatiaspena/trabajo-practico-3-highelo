package com.example.highelo.universidad.trabajopractico3.controller;

import com.example.highelo.universidad.trabajopractico3.model.Cancion;
import com.example.highelo.universidad.trabajopractico3.model.Genero;
import com.example.highelo.universidad.trabajopractico3.services.CancionService;
import com.example.highelo.universidad.trabajopractico3.services.RecomendacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/canciones")
public class CancionController {
    private final CancionService cancionService;
    private final RecomendacionService recomendacionService;

    public CancionController(CancionService cancionService, RecomendacionService recomendacionService) {
        this.cancionService = cancionService;
        this.recomendacionService = recomendacionService;
    }

    @GetMapping
    public ResponseEntity<List<Cancion>> listar(@RequestParam(required = false) Integer page,
                                                @RequestParam(required = false) Integer size) {
        return ResponseEntity.ok(cancionService.listar(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cancion> buscarPorId(@PathVariable String id) {
        return cancionService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Cancion>> buscar(@RequestParam String titulo) {
        return ResponseEntity.ok(cancionService.buscarPorTitulo(titulo));
    }

    @PostMapping("/{id}/reproducir")
    public ResponseEntity<Map<String, Object>> reproducir(@PathVariable String id) {
        try {
            int total = cancionService.reproducir(id);
            return ResponseEntity.ok(Map.of("id", id, "reproducciones", total));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/{id}/reproducir/concurrente")
    public ResponseEntity<Map<String, Object>> reproducirConcurrente(
            @PathVariable String id,
            @RequestParam(defaultValue = "100") int veces,
            @RequestParam(defaultValue = "10") int hilos) {
        try {
            int total = cancionService.reproducirConcurrente(id, veces, hilos);
            return ResponseEntity.ok(Map.of("id", id, "reproducciones", total, "hilos", hilos, "veces", veces));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/filtro-compuesto")
    public ResponseEntity<List<Cancion>> filtroCompuesto(
            @RequestParam(required = false) Genero genero,
            @RequestParam(required = false) String artista,
            @RequestParam(required = false) Integer anioDesde,
            @RequestParam(required = false) Integer anioHasta,
            @RequestParam(required = false) Double ratingMinimo) {
        return ResponseEntity.ok(cancionService.filtrarCompuesto(genero, artista, anioDesde, anioHasta, ratingMinimo));
    }

    @GetMapping("/top10")
    public ResponseEntity<List<Cancion>> top10() {
        return ResponseEntity.ok(cancionService.top10MasReproducidas());
    }

    @GetMapping("/estadisticas/promedio-duracion-por-genero")
    public ResponseEntity<Map<?, ?>> promedioDuracionPorGenero() {
        return ResponseEntity.ok(cancionService.promedioDuracionPorGenero());
    }

    @GetMapping("/estadisticas/artista-popular")
    public ResponseEntity<Map<String, String>> artistaPopular() {
        return ResponseEntity.ok(Map.of("artista", cancionService.artistaMasPopular().orElse("Sin datos")));
    }

    @GetMapping("/estadisticas/decadas")
    public ResponseEntity<Map<Integer, List<Cancion>>> decadas() {
        return ResponseEntity.ok(cancionService.distribucionPorDecadas());
    }

    @GetMapping("/playlist-automatica")
    public ResponseEntity<List<Cancion>> playlistAutomatica(@RequestParam int minutos) {
        return ResponseEntity.ok(cancionService.playlistAutomaticaExacta(minutos));
    }

    @GetMapping("/busqueda-binaria")
    public ResponseEntity<Map<String, Integer>> busquedaBinaria(@RequestParam String titulo) {
        return ResponseEntity.ok(Map.of("indice", cancionService.busquedaBinariaPorTitulo(titulo)));
    }

    @GetMapping("/ordenadas")
    public ResponseEntity<List<Cancion>> ordenadas() {
        return ResponseEntity.ok(cancionService.ordenarPersonalizado());
    }

    @GetMapping("/busqueda-lineal")
    public ResponseEntity<List<Cancion>> busquedaLineal(
            @RequestParam Genero genero,
            @RequestParam int anioMayorA,
            @RequestParam double ratingMayorA) {
        return ResponseEntity.ok(cancionService.busquedaLinealMultiple(genero, anioMayorA, ratingMayorA));
    }

    @GetMapping("/{id}/recomendaciones/genero")
    public ResponseEntity<List<Cancion>> recomendarGenero(@PathVariable String id) {
        return cancionService.buscarPorId(id)
                .map(base -> ResponseEntity.ok(recomendacionService.recomendarPorGenero(base)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/recomendaciones/popularidad")
    public ResponseEntity<List<Cancion>> recomendarPopularidad(@PathVariable String id) {
        return cancionService.buscarPorId(id)
                .map(base -> ResponseEntity.ok(recomendacionService.recomendarPorPopularidad(base)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/recomendaciones/descubrimiento")
    public ResponseEntity<List<Cancion>> recomendarDescubrimiento(@PathVariable String id) {
        return cancionService.buscarPorId(id)
                .map(base -> ResponseEntity.ok(recomendacionService.recomendarDescubrimiento(base)))
                .orElse(ResponseEntity.notFound().build());
    }
}

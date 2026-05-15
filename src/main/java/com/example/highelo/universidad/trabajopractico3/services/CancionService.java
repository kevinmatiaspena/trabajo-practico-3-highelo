package com.example.highelo.universidad.trabajopractico3.services;


import org.springframework.stereotype.Service;

import com.example.highelo.universidad.trabajopractico3.model.Cancion;
import com.example.highelo.universidad.trabajopractico3.model.Genero;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

@Service
public class CancionService {
    private final CatalogoService catalogoService;

    public CancionService(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    public List<Cancion> listar(Integer page, Integer size) {
        List<Cancion> lista = catalogoService.getCanciones();
        if (page == null || size == null) return lista;
        int from = page * size;
        int to = Math.min(from + size, lista.size());
        if (from >= lista.size()) return List.of();
        return lista.subList(from, to);
    }

    public Optional<Cancion> buscarPorId(String id) {
        return catalogoService.getCanciones().stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public List<Cancion> buscarPorTitulo(String titulo) {
        return catalogoService.getCanciones().stream()
                .filter(c -> c.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .toList();
    }

    public List<Cancion> playlistAutomaticaExacta(int minutos) {
        int objetivoSegundos = minutos * 60;
        List<Cancion> catalogo = catalogoService.getCanciones().stream().toList();
        List<Cancion> actual = new ArrayList<>();
        List<Cancion> resultado = new ArrayList<>();
        resolverPlaylist(catalogo, 0, objetivoSegundos, actual, resultado);
        return resultado;
    }

    private boolean resolverPlaylist(List<Cancion> canciones, int indice, int restante,
                                     List<Cancion> actual, List<Cancion> resultado) {
        if (restante == 0) {
            resultado.clear();
            resultado.addAll(actual);
            return true;
        }
        if (restante < 0 || indice >= canciones.size()) {
            return false;
        }

        Cancion actualCancion = canciones.get(indice);
        actual.add(actualCancion);
        if (resolverPlaylist(canciones, indice + 1, restante - actualCancion.getDuracionSegundos(), actual, resultado)) {
            return true;
        }

        actual.remove(actual.size() - 1);
        return resolverPlaylist(canciones, indice + 1, restante, actual, resultado);
    }

    public int reproducir(String id) {
        Cancion cancion = buscarPorId(id).orElseThrow();
        cancion.reproducir();
        return cancion.getTotalReproducciones();
    }

    public int reproducirConcurrente(String id, int totalIncrementos, int hilos) throws InterruptedException {
        Cancion cancion = buscarPorId(id).orElseThrow();
        ExecutorService executor = Executors.newFixedThreadPool(hilos);
        CountDownLatch latch = new CountDownLatch(totalIncrementos);

        for (int i = 0; i < totalIncrementos; i++) {
            executor.submit(() -> {
                cancion.reproducir();
                latch.countDown();
            });
        }

        latch.await();
        executor.shutdown();
        return cancion.getTotalReproducciones();
    }

    public IntSummaryStatistics resumenDuraciones() {
        return catalogoService.getCanciones().stream()
                .collect(Collectors.summarizingInt(Cancion::getDuracionSegundos));
    }

    public List<Cancion> filtrarCompuesto(Genero genero, String artista, Integer anioDesde,
                                          Integer anioHasta, Double ratingMinimo) {
        return catalogoService.getCanciones().stream()
                .filter(c -> genero == null || c.getGenero() == genero)
                .filter(c -> artista == null || c.getArtista().getNombre().equalsIgnoreCase(artista))
                .filter(c -> anioDesde == null || c.getFechaLanzamiento().getYear() >= anioDesde)
                .filter(c -> anioHasta == null || c.getFechaLanzamiento().getYear() <= anioHasta)
                .filter(c -> ratingMinimo == null || c.getRating() >= ratingMinimo)
                .toList();
    }

    public List<Cancion> top10MasReproducidas() {
        return catalogoService.getCanciones().stream()
                .sorted(Comparator.comparingInt(Cancion::getTotalReproducciones).reversed())
                .limit(10)
                .toList();
    }

    public Map<Genero, Double> promedioDuracionPorGenero() {
        return catalogoService.getCanciones().stream()
                .collect(Collectors.groupingBy(
                        Cancion::getGenero,
                        Collectors.averagingInt(Cancion::getDuracionSegundos)
                ));
    }

    public Optional<String> artistaMasPopular() {
        return catalogoService.getCanciones().stream()
                .collect(Collectors.groupingBy(
                        c -> c.getArtista().getNombre(),
                        Collectors.summingInt(Cancion::getTotalReproducciones)
                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    public Map<Integer, List<Cancion>> distribucionPorDecadas() {
        return catalogoService.getCanciones().stream()
                .collect(Collectors.groupingBy(c -> (c.getFechaLanzamiento().getYear() / 10) * 10));
    }

    public int busquedaBinariaPorTitulo(String titulo) {
        List<Cancion> ordenadas = catalogoService.getCanciones().stream()
                .sorted()
                .toList();

        int izquierda = 0;
        int derecha = ordenadas.size() - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            Cancion cancion = ordenadas.get(medio);
            int comparacion = cancion.getTitulo().compareToIgnoreCase(titulo);

            if (comparacion == 0) return medio;
            if (comparacion < 0) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        return -1;
    }

    public List<Cancion> ordenarPersonalizado() {
        return catalogoService.getCanciones().stream()
                .sorted(Comparator.comparing(Cancion::getGenero)
                        .thenComparing(Comparator.comparingDouble(Cancion::getRating).reversed())
                        .thenComparing(Cancion::getTitulo, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Cancion> busquedaLinealMultiple(Genero genero, int anioMayorA, double ratingMayorA) {
        List<Cancion> resultado = new ArrayList<>();
        for (Cancion cancion : catalogoService.getCanciones()) {
            boolean coincideGenero = cancion.getGenero() == genero;
            boolean coincideAnio = cancion.getFechaLanzamiento().getYear() > anioMayorA;
            boolean coincideRating = cancion.getRating() > ratingMayorA;

            if (coincideGenero && coincideAnio && coincideRating) {
                resultado.add(cancion);
            }
        }
        return resultado;
    }
}

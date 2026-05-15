package com.example.highelo.universidad.trabajopractico3.controller;

import com.example.highelo.universidad.trabajopractico3.model.Album;
import com.example.highelo.universidad.trabajopractico3.services.AlbumService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/albumes")
public class AlbumController {
    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @GetMapping
    public ResponseEntity<List<Album>> listar(@RequestParam(required = false) Integer page,
                                              @RequestParam(required = false) Integer size) {
        return ResponseEntity.ok(albumService.listar(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Album> buscarPorId(@PathVariable String id) {
        return albumService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Album>> buscar(@RequestParam String nombre) {
        return ResponseEntity.ok(albumService.buscarPorNombre(nombre));
    }
}
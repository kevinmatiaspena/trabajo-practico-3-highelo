package com.example.highelo.universidad.trabajopractico3.controller;

import com.example.highelo.universidad.trabajopractico3.model.Productora;
import com.example.highelo.universidad.trabajopractico3.services.ProductoraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productoras")
public class ProductoraController {
    private final ProductoraService productoraService;

    public ProductoraController(ProductoraService productoraService) {
        this.productoraService = productoraService;
    }

    @GetMapping
    public ResponseEntity<List<Productora>> listar(@RequestParam(required = false) Integer page,
                                                   @RequestParam(required = false) Integer size) {
        return ResponseEntity.ok(productoraService.listar(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Productora> buscarPorId(@PathVariable String id) {
        return productoraService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Productora>> buscar(@RequestParam String nombre) {
        return ResponseEntity.ok(productoraService.buscarPorNombre(nombre));
    }
}
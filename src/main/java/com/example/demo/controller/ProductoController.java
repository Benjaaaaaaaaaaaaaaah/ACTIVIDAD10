package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Repository.ProductoRepository;
import com.example.demo.models.Producto;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository repo;

    // POST: guarda un producto
    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        return repo.save(producto);
    }

    // GET: devuelve todos los productos
    @GetMapping
    public Iterable<Producto> listar() {
        return repo.findAll();
    }
}
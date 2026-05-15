package com.reboot.castellon.controller;

import com.reboot.castellon.model.Producto;
import com.reboot.castellon.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ApiController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/productos")
    public List<Producto> getProductos() {
        return productoRepository.findAll();
    }

    @GetMapping("/productos/{id}")
    public Producto getProducto(@PathVariable Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    @GetMapping("/productos/categoria/{categoria}")
    public List<Producto> getProductosPorCategoria(@PathVariable String categoria) {
        return productoRepository.findByCategoria(categoria);
    }
}
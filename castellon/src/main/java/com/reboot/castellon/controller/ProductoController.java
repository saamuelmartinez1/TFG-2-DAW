package com.reboot.castellon.controller;

import com.reboot.castellon.model.Producto;
import com.reboot.castellon.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Controller
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/pantallas")
    public String pantallas(Model model) {
        List<Producto> productos = productoRepository.findByCategoria("Pantallas");
        model.addAttribute("productos", productos);
        return "pantallas";
    }

    @GetMapping("/producto/{id}")
    public String producto(@PathVariable Long id, Model model) {
        Optional<Producto> producto = productoRepository.findById(id);
        if (producto.isPresent()) {
            model.addAttribute("producto", producto.get());
        } else {
            return "redirect:/pantallas";
        }
        return "producto";
    }
}

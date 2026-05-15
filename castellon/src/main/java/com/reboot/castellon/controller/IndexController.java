package com.reboot.castellon.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @GetMapping("/")
    public String index() { return "index"; }

    @GetMapping("/carrito")
    public String carrito() { return "carrito"; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/hardware")
    public String hardware() { return "hardware"; }

    @GetMapping("/perifericos")
    public String perifericos() { return "perifericos"; }

    @GetMapping("/proyectores")
    public String proyectores() { return "proyectores"; }
}

package com.reboot.castellon.controller;

import com.reboot.castellon.model.Usuario;
import com.reboot.castellon.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/guardar-usuario")
    public ResponseEntity<Map<String, String>> guardarUsuario(@RequestBody Map<String, String> datos) {
        String nombre = datos.get("nombre");
        String email  = datos.get("email");
        String foto   = datos.get("foto");

        Optional<Usuario> existente = usuarioRepository.findByEmail(email);
        if (existente.isEmpty()) {
            Usuario usuario = new Usuario();
            usuario.setNombre(nombre);
            usuario.setEmail(email);
            usuario.setFoto(foto);
            usuarioRepository.save(usuario);
            return ResponseEntity.ok(Map.of("estado", "usuario creado"));
        }
        return ResponseEntity.ok(Map.of("estado", "usuario existe"));
    }
}

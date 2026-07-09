package com.example.Gimnacio.controller;

import com.example.Gimnacio.model.cliente;
import com.example.Gimnacio.repository.clienterepository;
import com.example.Gimnacio.service.clienteservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class clientecontroller {
    @Autowired
    private clienteservice clienteservice;

    @Autowired
    private clienterepository clienterepository;

    @GetMapping("/guardar")
    public String guardarcliente(@RequestParam String nombre,
                                 @RequestParam String telefono,
                                 @RequestParam String correo,
                                 @RequestParam Integer edad,
                                 @RequestParam Integer peso) {
        try {
            return clienteservice.registrarcliente(nombre, telefono, correo, edad, peso);
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/Listar")
    public List<cliente> listarcliente() {
        return clienteservice.listarcliente();
    }

    @PutMapping("/actualizar")
    public String actualizar(@RequestParam Long id,
                             @RequestParam String nombre,
                             @RequestParam String correo,
                             @RequestParam Integer edad,
                             @RequestParam Integer peso) {
        return clienteservice.actualizarcliente(id, nombre, correo, edad, peso);
    }

    @DeleteMapping("/eliminar")
    public String eliminar(@RequestParam Long id) {
        return clienteservice.eliminarcliente(id);
    }

    @GetMapping("/clientes/{id}")
    public ResponseEntity<cliente> obtenerClientePorId(@PathVariable Long id) {
        Optional<cliente> clienteEncontrado = clienterepository.findById(id);
        return clienteEncontrado.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
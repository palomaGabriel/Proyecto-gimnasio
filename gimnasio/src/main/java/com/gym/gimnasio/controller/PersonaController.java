package com.gym.gimnasio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.gym.gimnasio.models.Persona;
import com.gym.gimnasio.service.PersonaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/personas")
@Tag(name = "Personas", description = "Operaciones relacionadas con personas")
public class PersonaController {

    @Autowired
    private PersonaService service;

    @Operation(summary = "Guardar una persona")
    @PostMapping
    public Persona guardar(@RequestBody Persona persona) {
        return service.guardar(persona);
    }

    @Operation(summary = "Listar todas las personas")
    @GetMapping
    public List<Persona> listar() {
        return service.listar();
    }

    @Operation(summary = "Buscar persona por ID")
    @GetMapping("/{id}")
    public Persona buscar(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Eliminar persona por ID")
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
package com.EduTrackAppWEB.demo.controller;

import com.EduTrackAppWEB.demo.model.Estudiante;
import com.EduTrackAppWEB.demo.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador del módulo de estudiantes.
 */
@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    // Listar estudiantes
    @GetMapping
    public List<Estudiante> listar() {
        return service.listar();
    }

    // Guardar estudiante
    @PostMapping
    public Estudiante guardar(@RequestBody Estudiante estudiante) {
        return service.guardar(estudiante);
    }

    // Buscar estudiante por ID
    @GetMapping("/{id}")
    public Optional<Estudiante> buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // Eliminar estudiante
    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "Estudiante eliminado correctamente.";
    }
}
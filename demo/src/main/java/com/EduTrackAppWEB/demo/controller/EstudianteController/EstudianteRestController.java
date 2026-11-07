
package com.EduTrackAppWEB.demo.controller;

import com.EduTrackAppWEB.demo.model.Estudiante;
import com.EduTrackAppWEB.demo.service.EstudianteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST encargado de gestionar
 * las operaciones de estudiantes mediante API.
 */
@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteRestController {

    @Autowired
    private EstudianteService service;

    // Consultar todos los estudiantes
    @GetMapping
    public List<Estudiante> listar() {
        return service.listar();
    }

    // Consultar estudiante por ID
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> buscar(@PathVariable Long id) {

        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Registrar un estudiante
    @PostMapping
    public ResponseEntity<Estudiante> registrar(
            @RequestBody Estudiante estudiante) {

        Estudiante nuevo = service.guardar(estudiante);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // Actualizar un estudiante
    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(
            @PathVariable Long id,
            @RequestBody Estudiante estudiante) {

        return service.actualizar(id, estudiante)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar un estudiante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        if (service.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}

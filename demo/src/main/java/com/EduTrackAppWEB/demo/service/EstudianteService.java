package com.EduTrackAppWEB.demo.service;

import com.EduTrackAppWEB.demo.model.Estudiante;
import com.EduTrackAppWEB.demo.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que contiene la lógica del módulo de estudiantes.
 */
@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository repository;

    // Guardar un estudiante
    public Estudiante guardar(Estudiante estudiante) {
        return repository.save(estudiante);
    }

    // Listar estudiantes
    public List<Estudiante> listar() {
        return repository.findAll();
    }

    // Buscar estudiante por ID
    public Optional<Estudiante> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // Eliminar estudiante
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    // Actualizar los datos de un estudiante
    public Optional<Estudiante> actualizar(Long id, Estudiante datos) {

        return repository.findById(id).map(estudiante -> {

            estudiante.setDocumento(datos.getDocumento());
            estudiante.setNombre(datos.getNombre());
            estudiante.setApellido(datos.getApellido());
            estudiante.setCorreo(datos.getCorreo());
            estudiante.setTelefono(datos.getTelefono());

            return repository.save(estudiante);
        });
    }

}
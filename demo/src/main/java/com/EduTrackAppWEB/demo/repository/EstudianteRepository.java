package com.EduTrackAppWEB.demo.repository;

import com.EduTrackAppWEB.demo.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para gestionar los estudiantes.
 */
@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

}
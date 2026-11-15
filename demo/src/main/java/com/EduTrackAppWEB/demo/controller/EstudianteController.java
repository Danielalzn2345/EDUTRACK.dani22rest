
package com.EduTrackAppWEB.demo.controller;

import com.EduTrackAppWEB.demo.model.Estudiante;
import com.EduTrackAppWEB.demo.service.EstudianteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Optional;

/**
 * Controlador encargado de gestionar las operaciones
 * relacionadas con los estudiantes.
 */
@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService service;

    // Mostrar lista de estudiantes
    @GetMapping
    public String listar(Model model) {

        List<Estudiante> estudiantes = service.listar();

        model.addAttribute("estudiantes", estudiantes);

        return "listaEstudiantes";
    }

    // Abrir formulario para registrar estudiante
    @GetMapping("/nuevo")
    public String nuevoEstudiante(Model model) {

        model.addAttribute("estudiante", new Estudiante());

        return "nuevo-estudiante";
    }

    // Guardar estudiante
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Estudiante estudiante) {

        service.guardar(estudiante);

        return "redirect:/estudiantes";
    }

    // Buscar estudiante por ID
    @GetMapping("/buscar/{id}")
    @ResponseBody
    public Optional<Estudiante> buscar(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    // Eliminar estudiante
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {

        service.eliminar(id);

        return "redirect:/estudiantes";
    }
}

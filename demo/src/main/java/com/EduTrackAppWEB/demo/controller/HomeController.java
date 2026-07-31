package com.EduTrackAppWEB.demo.controller;

import com.EduTrackAppWEB.demo.model.Estudiante;
import com.EduTrackAppWEB.demo.service.EstudianteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

/**
 * Controlador encargado de mostrar la página principal.
 */
@Controller
public class HomeController {

    @Autowired
    private EstudianteService service;


    // Página principal con la lista de estudiantes
    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("estudiantes", service.listar());

        return "index";
    }


    // Abrir formulario de nuevo estudiante
    @GetMapping("/nuevo")
    public String nuevoEstudiante(Model model) {

        model.addAttribute("estudiante", new Estudiante());

        return "nuevo-estudiante";
    }


    // Guardar estudiante en la base de datos
    @PostMapping("/guardar")
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante) {

        service.guardar(estudiante);

        return "redirect:/";
    }
}
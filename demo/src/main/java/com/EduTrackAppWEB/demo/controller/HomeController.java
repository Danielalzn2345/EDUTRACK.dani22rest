package com.EduTrackAppWEB.demo.controller;

import com.EduTrackAppWEB.demo.model.Estudiante;
import com.EduTrackAppWEB.demo.service.EstudianteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

// Controlador principal de EduTrack
@Controller
public class HomeController {

    @Autowired
    private EstudianteService service;

    // Mostrar la página principal con la lista de estudiantes
    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("estudiantes", service.listar());

        return "index";
    }

    // Mostrar formulario para registrar un nuevo estudiante
    @GetMapping("/nuevo")
    public String nuevoEstudiante(Model model) {

        model.addAttribute("estudiante", new Estudiante());

        return "ListaEstudiantes";
    }

    // Guardar estudiante en la base de datos
    @PostMapping("/guardar")
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante) {

        service.guardar(estudiante);

        return "redirect:/";
    }

    // Mostrar página de inicio de sesión
    @GetMapping("/login")
    public String login() {

        return "login";
    }

    // Mostrar página de registro
    @GetMapping("/registro")
    public String registro() {

        return "registro";
    }

}
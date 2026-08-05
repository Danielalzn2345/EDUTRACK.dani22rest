package com.EduTrackAppWEB.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.EduTrackAppWEB.demo.model.Usuario;
import com.EduTrackAppWEB.demo.service.UsuarioService;

/**
 * Controlador encargado de gestionar
 * el registro e inicio de sesión de usuarios.
 */
@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService service;


    // Mostrar página de login
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }


    // Mostrar página de registro
    @GetMapping("/registro")
    public String mostrarRegistro() {
        return "registro";
    }


    /**
     * Servicio web para validar el inicio de sesión.
     */
    @PostMapping("/login")
    @ResponseBody
    public String login(Usuario usuario) {

        return service.autenticar(usuario);

    }


    // Registro de usuario
    @PostMapping("/registrar")
    @ResponseBody
    public String registrar(Usuario usuario) {

        return service.registrar(usuario);

    }

}


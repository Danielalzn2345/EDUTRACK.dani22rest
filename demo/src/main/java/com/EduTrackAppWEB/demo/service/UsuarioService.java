package com.EduTrackAppWEB.demo.service;

import org.springframework.stereotype.Service;
import com.EduTrackAppWEB.demo.model.Usuario;

/**
 * Servicio encargado de validar
 * el inicio de sesión de los usuarios.
 */
@Service
public class UsuarioService {

    // Usuario y contraseña de prueba para autenticación
    private final String usuarioCorrecto = "admin";
    private final String contraseñaCorrecta = "12345";


    /**
     * Método que verifica si los datos ingresados
     * son correctos.
     */
    public String autenticar(Usuario usuario) {

        if (usuario.getUsuario().equals(usuarioCorrecto)
                && usuario.getContraseña().equals(contraseñaCorrecta)) {

            return "Autenticación satisfactoria";

        } else {

            return "Error en la autenticación";
        }
    }


    /**
     * Método encargado de registrar usuarios.
     */
    public String registrar(Usuario usuario) {

        return "Usuario registrado correctamente";

    }

}

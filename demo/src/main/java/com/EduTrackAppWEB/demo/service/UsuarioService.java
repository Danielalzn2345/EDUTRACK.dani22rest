
package com.EduTrackAppWEB.demo.service;

import org.springframework.stereotype.Service;
import com.EduTrackAppWEB.demo.model.Usuario;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Servicio encargado de registrar usuarios
 * y validar sus credenciales de inicio de sesión.
 */
@Service
public class UsuarioService {

    // Almacena temporalmente los usuarios registrados.
    // La clave es el nombre de usuario y el valor es su contraseña.
    private final Map<String, String> usuarios = new ConcurrentHashMap<>();

    // Constructor que registra un usuario de prueba.
    public UsuarioService() {
        usuarios.put("admin", "12345");
    }

    /**
     * Verifica si el usuario existe y si su contraseña es correcta.
     */
    public String autenticar(Usuario usuario) {

        // Comprueba que se hayan enviado los datos necesarios.
        if (usuario == null
                || usuario.getUsuario() == null
                || usuario.getContraseña() == null) {
            return "Error en la autenticación";
        }

        // Busca la contraseña asociada al usuario.
        String contraseñaGuardada = usuarios.get(usuario.getUsuario());

        // Compara las credenciales ingresadas con las registradas.
        if (contraseñaGuardada != null
                && contraseñaGuardada.equals(usuario.getContraseña())) {
            return "Autenticación satisfactoria";
        }

        return "Error en la autenticación";
    }

    /**
     * Registra un usuario nuevo si los datos son válidos
     * y el nombre de usuario todavía no existe.
     */
    public String registrar(Usuario usuario) {

        // Valida que el usuario y la contraseña no estén vacíos.
        if (usuario == null
                || usuario.getUsuario() == null
                || usuario.getContraseña() == null
                || usuario.getUsuario().isBlank()
                || usuario.getContraseña().isBlank()) {
            return "El usuario y la contraseña son obligatorios";
        }

        String nombreUsuario = usuario.getUsuario().trim();

        // Registra el usuario únicamente si el nombre no existe.
        if (usuarios.putIfAbsent(
                nombreUsuario, usuario.getContraseña()) == null) {
            return "Usuario registrado correctamente";
        }

        return "El usuario ya está registrado";
    }
}


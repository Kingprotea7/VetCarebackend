package com.example.proyecto.servicios;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.proyecto.entidades.Usuario;
import com.example.proyecto.repositorios.UsuarioRepositorio;

import jakarta.transaction.Transactional;


@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public Map<String, String> registrarUsuario(String nombre, String dni, String telefono, String correo,
            String usuario, String clave) {
        Map<String, String> respuesta = new HashMap<>();
        try {
            usuarioRepositorio.registrarUsuario(nombre, dni, telefono, correo, usuario, clave);
            respuesta.put("estado", "OK");
            respuesta.put("mensaje", "Usuario registrado correctamente");
        } catch (Exception e) {
            respuesta.put("estado", "ERROR");

            String msg = e.getMessage();
            if (msg != null) {
                if (msg.contains("DNI_DUPLICADO")) {
                    respuesta.put("mensaje", "El DNI ya existe");
                } else if (msg.contains("TELEFONO_DUPLICADO")) {
                    respuesta.put("mensaje", "El teléfono ya existe");
                } else if (msg.contains("CORREO_DUPLICADO")) {
                    respuesta.put("mensaje", "El correo ya existe");
                } else if (msg.contains("USUARIO_DUPLICADO")) {
                    respuesta.put("mensaje", "El usuario ya existe");
                } else {
                    // si viene otra excepción desconocida
                    respuesta.put("mensaje", "Error al registrar usuario");
                }
            } else {
                respuesta.put("mensaje", "Error al registrar usuario");
            }
        }
        return respuesta;
    }
   public List<Usuario> listarUsuarios() {
        return usuarioRepositorio.findAll();
    }
    
  public Usuario editarUsuario(Integer id, Usuario u) {
    Usuario existente = usuarioRepositorio.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    existente.setNombre(u.getNombre());
    existente.setDni(u.getDni());
    existente.setCorreo(u.getCorreo());
    existente.setTelefono(u.getTelefono());
    existente.setUsuario(u.getUsuario());

    if (u.getClave() != null && !u.getClave().isEmpty()) {
        existente.setClave(u.getClave());
    }

    return usuarioRepositorio.save(existente);
}

@Transactional
public void eliminarUsuario(Integer id) {
    if (!usuarioRepositorio.existsById(id)) {
        throw new RuntimeException("Usuario no encontrado");
    }
    usuarioRepositorio.deleteById(id);
}


}
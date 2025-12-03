package com.example.proyecto.Controladores;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.proyecto.entidades.Usuario;

import com.example.proyecto.servicios.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "http://localhost:4200")
public class UsuarioControlador {
  @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/registrar")
    public Map<String, String> registrarUsuario(@RequestBody Usuario usuario) {
      return usuarioService.registrarUsuario(
          usuario.getNombre(),
          usuario.getDni(),
          usuario.getTelefono(),
          usuario.getCorreo(),
          usuario.getUsuario(),
          usuario.getClave());
    }

     @GetMapping("/listar")
    public List<Usuario> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    @PutMapping("/editar/{id}")
    public Map<String, String> editarUsuario(@PathVariable Integer id, @RequestBody Usuario usuario) {
      try {
        Usuario actualizado = usuarioService.editarUsuario(id, usuario);
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("estado", "OK");
        respuesta.put("mensaje", "Usuario editado correctamente");
        return respuesta;
      } catch (Exception e) {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("estado", "ERROR");
        respuesta.put("mensaje", e.getMessage() != null ? e.getMessage() : "Error al editar usuario");
        return respuesta;
      }
    }

    @DeleteMapping("/eliminar/{id}")
    public Map<String, String> eliminarUsuario(@PathVariable Integer id) {
      try {
        usuarioService.eliminarUsuario(id);
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("estado", "OK");
        respuesta.put("mensaje", "Usuario eliminado correctamente");
        return respuesta;
      } catch (Exception e) {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("estado", "ERROR");
        respuesta.put("mensaje", e.getMessage() != null ? e.getMessage() : "Error al eliminar usuario");
        return respuesta;
      }
    }
}

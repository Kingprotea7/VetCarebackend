package com.example.proyecto.servicios;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.proyecto.repositorios.UsuarioRepositorio;

@Service
public class loginService {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public LoginResponse login(String usuario, String clave) {
        List<Object[]> resultados = usuarioRepositorio.loginUsuario(usuario, clave);

        Object[] fila = resultados.get(0);
        Integer id = (Integer) fila[0];
        String nombre = (String) fila[1];
        String mensajeBD = (String) fila[2];
        String mensajeFinal = mensajeBD;

        return new LoginResponse(id, nombre, mensajeFinal);
    }

    public static class LoginResponse {
        public Integer id;
        public String nombre;
        public String mensaje;

        public LoginResponse(Integer id, String nombre, String mensaje) {
            this.id = id;
            this.nombre = nombre;
            this.mensaje = mensaje;
        }
    }
}

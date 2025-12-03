package com.example.proyecto.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.proyecto.servicios.loginService;
import com.example.proyecto.servicios.loginService.LoginResponse;

@RestController
@RequestMapping("/api/login")
@CrossOrigin(origins = "http://localhost:4200") 
public class LoginController {
    @Autowired
    private loginService loginService; 
    public static class LoginRequest {
        public String usuario;
        public String clave;
    }
    @PostMapping
    public LoginResponse login(@RequestBody LoginRequest request) {
        return loginService.login(request.usuario, request.clave);
    }
  

}
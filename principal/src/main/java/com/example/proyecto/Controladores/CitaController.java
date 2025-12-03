package com.example.proyecto.Controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.proyecto.entidades.Cita;
import com.example.proyecto.servicios.CitaService;

@RestController
@RequestMapping("/api/citas")

public class CitaController {

    @Autowired
    private CitaService citaService;

    @GetMapping("/listar")
    public List<Cita> listarCitas() {
        return citaService.listarCitas();
    }

    @PostMapping("/registrar")
    public ResponseEntity<String> registrarCita(@RequestBody Cita cita) {
        citaService.registrarCita(cita);
        return ResponseEntity.ok("Cita registrada correctamente");
    }



    
}

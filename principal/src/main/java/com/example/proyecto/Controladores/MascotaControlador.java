package com.example.proyecto.Controladores;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.example.proyecto.entidades.Mascota;
import com.example.proyecto.servicios.MascotaService;

@RestController
@RequestMapping("/api/mascotas")
public class MascotaControlador {

    @Autowired
    private MascotaService mascotaServicio;
    @PostMapping("/registrar")
    public String registrarMascota(@RequestBody Mascota mascota) {
        return mascotaServicio.registrarMascota(
                mascota.getNombre(),
                mascota.getEspecie(),
                mascota.getRaza(),
                mascota.getEdad(),
                mascota.getSexo(),
                mascota.getIdCliente());
    }
@GetMapping("/listar")
public ResponseEntity<List<Map<String, Object>>> listarMascotas() {
    List<Map<String, Object>> mascotas = mascotaServicio.listarMascotas();
    return ResponseEntity.ok(mascotas);
}


 @PutMapping("/editar/{id}")
    public String editarMascota(
        @PathVariable Integer id,
        @RequestBody Mascota request
    ) {
        return mascotaServicio.editarMascota(
            id,
            request.getNombre(),
            request.getEspecie(),
            request.getRaza(),
            request.getEdad(),
            request.getSexo(),
            request.getIdCliente()
        );
    }

    @DeleteMapping("/eliminar/{id}")
    public String eliminarMascota(@PathVariable Integer id) {
        return mascotaServicio.eliminarMascota(id);
    }





}
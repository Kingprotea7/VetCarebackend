package com.example.proyecto.servicios;

import java.util.List;
import java.util.Map;
import com.example.proyecto.repositorios.MascotaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.example.proyecto.entidades.Mascota;


@Service
public class MascotaService {

    private final MascotaRepositorio mascotaRepositorio;


 @Autowired
    private JdbcTemplate jdbcTemplate;

    MascotaService(MascotaRepositorio mascotaRepositorio) {
        this.mascotaRepositorio = mascotaRepositorio;
    }

    public List<Mascota> listarMascotasConCliente() {
        return mascotaRepositorio.findAllConCliente3();
    }
    public String registrarMascota(String nombre, String especie, String raza, Integer edad, String sexo, Integer idCliente) {
        String sql = "SELECT registrar_mascota(?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.queryForObject(sql, String.class, nombre, especie, raza, edad, sexo, idCliente);
    }


    public List<Map<String, Object>> listarMascotas() {
        String sql = "SELECT * FROM listar_mascotas()";
        return jdbcTemplate.queryForList(sql);
    }
    
    public List<Mascota> listarMascotas2() {
        return mascotaRepositorio.findAll();
    }

    public String eliminarMascota(Integer id) {
        try {
            String sql = "SELECT eliminar_mascota(?)";
          
            return jdbcTemplate.queryForObject(sql, String.class, id);
        } catch (Exception e) {
            return "Error en el servidor: " + e.getMessage();
        }
    }

    public String editarMascota(Integer id, String nombre, String especie, String raza, Integer edad, String sexo,
            Integer idCliente) {
        try {
            String sql = "SELECT editar_mascota(?, ?, ?, ?, ?, ?, ?)";
            return jdbcTemplate.queryForObject(sql, String.class, id, nombre, especie, raza, edad, sexo, idCliente);
        } catch (Exception e) {
            return "Error en el servidor: " + e.getMessage();
        }
    }


}

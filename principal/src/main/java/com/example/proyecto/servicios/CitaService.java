package com.example.proyecto.servicios;

import java.sql.Types;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.example.proyecto.entidades.Cita;
import com.example.proyecto.entidades.Cliente;
import com.example.proyecto.entidades.Mascota;
import com.example.proyecto.repositorios.CitaRepository;
import com.example.proyecto.repositorios.ClienteRepositorio;
import com.example.proyecto.repositorios.Map;
import com.example.proyecto.repositorios.MascotaRepositorio;

@Service
public class CitaService {


    @Autowired
    private CitaRepository citaRepository;

    public List<Cita> listarCitas() {
        return citaRepository.findAll();
    }

    public void registrarCita(Cita cita) {
        citaRepository.save(cita);
    }


}
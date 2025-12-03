package com.example.proyecto.repositorios;

import org.springframework.stereotype.Repository;

import com.example.proyecto.entidades.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {
    
}
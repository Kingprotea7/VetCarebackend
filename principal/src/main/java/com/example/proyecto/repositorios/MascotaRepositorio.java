package com.example.proyecto.repositorios;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import com.example.proyecto.entidades.Mascota;

public interface MascotaRepositorio extends JpaRepository<Mascota, Integer>{

 

    @Query("SELECT m FROM Mascota m JOIN Cliente c ON m.idCliente = c.id")
    List<Mascota> findAllConCliente3();
    @Procedure(procedureName = "registrar_mascota")
    String registrarMascota(
        @Param("p_nombre") String nombre,
        @Param("p_especie") String especie,
        @Param("p_raza") String raza,
        @Param("p_edad") Integer edad,
        @Param("p_sexo") String sexo,
        @Param("p_id_cliente") Integer idCliente
    );

    @Procedure(procedureName = "eliminar_mascota")
    String eliminarMascota(
            @Param("p_id") Integer id);

    @Procedure(procedureName = "editar_mascota")
    String editarMascota(
            @Param("p_id") Integer id,
            @Param("p_nombre") String nombre,
            @Param("p_especie") String especie,
            @Param("p_raza") String raza,
            @Param("p_edad") Integer edad,
            @Param("p_sexo") String sexo,
            @Param("p_id_cliente") Integer idCliente);
    
}

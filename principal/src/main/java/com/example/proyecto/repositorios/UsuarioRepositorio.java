package com.example.proyecto.repositorios;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.proyecto.entidades.Usuario;

import jakarta.transaction.Transactional;
@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {

    @Transactional
    @Modifying
    @Query(value = "CALL registrar_usuario(?1, ?2, ?3, ?4, ?5, ?6)", nativeQuery = true)
    void registrarUsuario(String nombre, String dni, String telefono, String correo, String usuario, String clave);

    @Query(value = "SELECT * FROM sp_login_usuario(:usuario, :clave)", nativeQuery = true)
    List<Object[]> loginUsuario(@Param("usuario") String usuario, @Param("clave") String clave);


    boolean existsByDni(String dni);

    boolean existsByTelefono(String telefono);

    boolean existsByCorreo(String correo);

    boolean existsByUsuario(String usuario);

  
    

}

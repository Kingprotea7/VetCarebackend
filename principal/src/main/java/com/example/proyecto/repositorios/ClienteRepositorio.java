package com.example.proyecto.repositorios;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.proyecto.entidades.Cliente;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.example.proyecto.entidades.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
public class ClienteRepositorio {


    
    @PersistenceContext
    private EntityManager em;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Transactional
    public String registrarCliente(String nombre, String dni, String telefono, String correo, String direccion) {
        return (String) em.createNativeQuery(
                "SELECT registrar_cliente(:nombre, :dni, :telefono, :correo, :direccion)")
                .setParameter("nombre", nombre)
                .setParameter("dni", dni)
                .setParameter("telefono", telefono)
                .setParameter("correo", correo)
                .setParameter("direccion", direccion)
                .getSingleResult();
    }

    @Transactional
    public String inhabilitarCliente(Integer id) {
        return (String) em.createNativeQuery(
                "SELECT inhabilitar_cliente(:id)")
                .setParameter("id", id)
                .getSingleResult();
    }

    @Transactional
    public String habilitarCliente(Integer id) {
        return (String) em.createNativeQuery(
                "SELECT habilitar_cliente(:id)")
                .setParameter("id", id)
                .getSingleResult();
    }

    public List<Map<String, Object>> listarClientesConMascotas() {
        String sql = "SELECT * FROM listar_clientes_con_mascotas()";
        return jdbcTemplate.queryForList(sql);
    }

    public List<Cliente> listarClientes() {
        return em.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();
    }
    
    @Transactional
    public String editarCliente(Integer id, String nombre, String dni, String telefono, String correo,
            String direccion) {
        return (String) em.createNativeQuery(
                "SELECT editar_cliente(:id, :nombre, :dni, :telefono, :correo, :direccion)")
                .setParameter("id", id)
                .setParameter("nombre", nombre)
                .setParameter("dni", dni)
                .setParameter("telefono", telefono)
                .setParameter("correo", correo)
                .setParameter("direccion", direccion)
                .getSingleResult();
    }

}

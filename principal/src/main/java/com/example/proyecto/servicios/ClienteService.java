package com.example.proyecto.servicios;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.proyecto.entidades.Cliente;
import com.example.proyecto.repositorios.ClienteRepositorio;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepositorio clienteRepositorio;
  
  
    public String registrar(String nombre, String dni, String telefono, String correo, String direccion) {
        return clienteRepositorio.registrarCliente(nombre, dni, telefono, correo, direccion);
    }

    public List<Map<String, Object>> listarClientesConMascotas() {
        try {
            return clienteRepositorio.listarClientesConMascotas();
        } catch (Exception e) {
            System.err.println("Error al listar clientes: " + e.getMessage());
            return List.of(Map.of("mensaje", "Error en el servidor: " + e.getMessage()));
        }
    }
    public List<Cliente> listarClientes() {
        return clienteRepositorio.listarClientes();
    }

    public String editar(Integer id, String nombre, String dni, String telefono, String correo, String direccion) {
        return clienteRepositorio.editarCliente(id, nombre, dni, telefono, correo, direccion);
    }

    public void inhabilitar(Integer id) {
        clienteRepositorio.inhabilitarCliente(id);
    }
    
    public void habilitar(Integer id) {
        clienteRepositorio.habilitarCliente(id);
    }

}

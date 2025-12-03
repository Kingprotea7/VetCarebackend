package com.example.proyecto.Controladores;

import java.util.List;
import java.util.Map;
import com.example.proyecto.servicios.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.proyecto.entidades.Cliente;
import com.example.proyecto.entidades.Mascota;
import com.example.proyecto.servicios.ClienteService;


@RestController
@RequestMapping("/api/clientes")
public class ClienteControlador {

    private final MascotaService mascotaService;

    @Autowired
    private ClienteService clienteService;

    ClienteControlador(MascotaService mascotaService) {
        this.mascotaService = mascotaService;
    }

    @PostMapping("/registrar")
    public Map<String, String> registrarCliente(@RequestBody Map<String, String> body) {
        String nombre = body.get("nombre");
        String dni = body.get("dni");
        String telefono = body.get("telefono");
        String correo = body.get("correo");
        String direccion = body.get("direccion");

        String mensaje = clienteService.registrar(nombre, dni, telefono, correo, direccion);
        return Map.of("mensaje", mensaje);
    }


@GetMapping("/listar")
public ResponseEntity<?> listarClientesConMascotas() {
    try {
        List<Map<String, Object>> resultado = clienteService.listarClientesConMascotas();
        return ResponseEntity.ok(resultado);
    } catch (Exception e) {
        System.err.println("Error al listar clientes: " + e.getMessage());
        return ResponseEntity.status(500).body(Map.of("mensaje", "Error en el servidor: " + e.getMessage()));
    }
}
 @GetMapping("/listar2")
    public List<Cliente> listarClientes() {
        return clienteService.listarClientes();
    }

    @PutMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Integer id, @RequestBody Cliente c) {
        return clienteService.editar(id, c.getNombre(), c.getDni(), c.getTelefono(), c.getCorreo(), c.getDireccion());
    }

    @PutMapping("/inhabilitar/{id}")
    public void inhabilitar(@PathVariable Integer id) {
        clienteService.inhabilitar(id);
    }
    
    @PutMapping("/habilitar/{id}")
    public ResponseEntity<String> habilitarCliente(@PathVariable Integer id) {
        try {
            clienteService.habilitar(id);
            return ResponseEntity.ok("Cliente habilitado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al habilitar cliente: " + e.getMessage());
        }
    }   






       @GetMapping("/clientes")
    public List<Cliente> obtenerClientes() {
        return clienteService.listarClientes();
    }

 

}

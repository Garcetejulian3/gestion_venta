package com.gestion_ventas.gestion_ventas.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.gestion_ventas.gestion_ventas.models.Cliente;
import com.gestion_ventas.gestion_ventas.services.ClienteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class ClienteController {

    @Autowired
    ClienteService clienteServis;

    @PostMapping("/clientes/crear")
    public String saveClientes(@RequestBody Cliente cliente) {
        clienteServis.saveCliente(cliente);  
        return "El cliente: " + cliente.getNombre() + " Se guardo correctamente";
    }

    @GetMapping("/clientes")
    public List<Cliente> traerClientes() {
        List<Cliente> listaClientes = new ArrayList<>();
        listaClientes = clienteServis.getCleintes();
        return listaClientes;
    }
    
    @GetMapping("/clientes/{id_cliente}")
    public Cliente findClienteById(@PathVariable Long id_cliente) {
        Cliente cliente = clienteServis.findClienteById(id_cliente);
        return cliente;
    }

    @DeleteMapping("/clientes/eliminacion/{id_cliente}")
    public String deleteCliente(@PathVariable Long id_cliente){
        clienteServis.deleteCliente(id_cliente);
        return "El cliente con ID: " + id_cliente + " Se elimino correctamente";
    }

    @PutMapping("/clientes/editar")
    public String editClientes(@RequestBody Cliente cliente) {
        clienteServis.editCliente(cliente);
        return "El cliente: " + cliente.getNombre() + " Se edito correctamente";
    }
    
}

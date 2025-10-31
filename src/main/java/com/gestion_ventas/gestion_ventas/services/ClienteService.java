package com.gestion_ventas.gestion_ventas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gestion_ventas.gestion_ventas.models.Cliente;
import com.gestion_ventas.gestion_ventas.repository.IClienteRepository;
import com.gestion_ventas.gestion_ventas.services.impl.IClienteService;
@Service
public class ClienteService implements IClienteService{

    @Autowired
    IClienteRepository clienteRepo;

    @Override
    public void saveCliente(Cliente cliente) {
        clienteRepo.save(cliente);
    }

    @Override
    public List<Cliente> getCleintes() {
        List<Cliente>listaClientes = clienteRepo.findAll();
        return listaClientes;
    }

    @Override
    public Cliente findClienteById(Long id_cliente) {
        Cliente cliente = clienteRepo.findById(id_cliente).orElse(null);
        return cliente;
    }

    @Override
    public void deleteCliente(Long id_cliente) {
        clienteRepo.deleteById(id_cliente);
    }

    @Override
    public void editCliente(Cliente cliente) {
        clienteRepo.save(cliente);

    }

}

package com.gestion_ventas.gestion_ventas.services.impl;

import java.util.List;

import com.gestion_ventas.gestion_ventas.models.Cliente;

public interface IClienteService {

    // metodo para guardar
    public void saveCliente(Cliente cliente);
    // metodo para traer todos de la base de datos
    public List<Cliente> getCleintes();
    // metodo para traer por id
    public Cliente findClienteById(Long id_cliente);
    // metodo para eliminar
    public void deleteCliente(Long id_cliente);
    // metodo para editar
    public void editCliente(Cliente cliente);
}

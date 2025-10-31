package com.gestion_ventas.gestion_ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestion_ventas.gestion_ventas.models.Cliente;
@Repository
public interface IClienteRepository extends JpaRepository<Cliente,Long> {

}

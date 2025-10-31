package com.gestion_ventas.gestion_ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestion_ventas.gestion_ventas.models.Producto;
import java.util.List;

@Repository
public interface IProductoRepository extends JpaRepository<Producto,Long>{

    public List<Producto> findByCantidadDisponibleLessThanEqual(Double cantidad_disponible);
}

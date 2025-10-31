package com.gestion_ventas.gestion_ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gestion_ventas.gestion_ventas.models.Venta;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface IVentaRepository extends JpaRepository<Venta,Long>{

    public List<Venta>findByFechaVenta(LocalDate fechaVenta);
}

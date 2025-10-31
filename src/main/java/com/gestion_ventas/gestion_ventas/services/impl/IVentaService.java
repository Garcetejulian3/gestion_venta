package com.gestion_ventas.gestion_ventas.services.impl;

import java.time.LocalDate;
import java.util.List;

import com.gestion_ventas.gestion_ventas.dto.VentaFechaTotal;
import com.gestion_ventas.gestion_ventas.models.Venta;

public interface IVentaService {

    // metodo para guardar
    public void saveVenta(Venta venta);
    // metodo para traer todos de la base de datos
    public List<Venta> getVentas();
    // metodo para traer por id
    public Venta findVentaById(Long codigo_venta);
    // metodo para eliminar
    public void deleteVenta(Long codigo_venta);
    // metodo para editar
    public void editVenta(Venta venta);
    // metodo para obtener la sumatoria del monto y tambien cantidad total de ventas 
    //de un determinado dia 
    public VentaFechaTotal obtenerFechaTotal(LocalDate fechaVenta);

}

package com.gestion_ventas.gestion_ventas.services;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gestion_ventas.gestion_ventas.dto.VentaFechaTotal;
import com.gestion_ventas.gestion_ventas.models.DetalleVenta;
import com.gestion_ventas.gestion_ventas.models.Producto;
import com.gestion_ventas.gestion_ventas.models.Venta;
import com.gestion_ventas.gestion_ventas.repository.IProductoRepository;
import com.gestion_ventas.gestion_ventas.repository.IVentaRepository;
import com.gestion_ventas.gestion_ventas.services.impl.IVentaService;

import jakarta.transaction.Transactional;
@Service
public class VentaService implements IVentaService{

    @Autowired
    IVentaRepository ventaRepo;

    @Autowired
    IProductoRepository productoRepo;

    @Override
    @Transactional
    public void saveVenta(Venta venta) {

        Double totalVenta = 0.0;

        // recorro cada detalle (producto mas cantidad)
        for (DetalleVenta detalle:venta.getDetalleVentas()){

            // busco el producto en la base de datos
            Producto productoBD = productoRepo.findById(detalle.getUnProducto().getCodigo_producto())
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"+ detalle.getUnProducto().getCodigo_producto()));

            // verifico el stock
            if(productoBD.getCantidadDisponible() < detalle.getCantidad()){
                throw new RuntimeException("No hay stock disponible para el producto");
            }

            // asigno el precio del producto en la bd al precio unitario de detalleVenta
            detalle.setPrecioUnitario(productoBD.getCosto());

            // calculamos subtotal y sumamos al total de la venta 
            double subTotal = detalle.getCantidad() * detalle.getPrecioUnitario();
            totalVenta += subTotal;


            // descontamos del stock
            productoBD.setCantidadDisponible(productoBD.getCantidadDisponible() - detalle.getCantidad());
            productoRepo.save(productoBD);


            // relacion venta/detalle 
            detalle.setVenta(venta);
        }
        venta.setFechaVenta(LocalDate.now());
        venta.setTotal(totalVenta);
        
        ventaRepo.save(venta);
    }

    @Override
    public List<Venta> getVentas() {
        List<Venta> listaVentas = ventaRepo.findAll();
        return listaVentas;
    }

    @Override
    public Venta findVentaById(Long codigo_venta) {
        Venta venta = ventaRepo.findById(codigo_venta).orElse(null);
        return venta;
    }

    @Override
    public void deleteVenta(Long codigo_venta) {
        ventaRepo.deleteById(codigo_venta);
    }

    @Override
    public void editVenta(Venta venta) {
        ventaRepo.save(venta);
    }

    @Override
    public VentaFechaTotal obtenerFechaTotal(LocalDate fechaVenta) {
        Double sumaToriaTotal = 0.0;
        VentaFechaTotal ventaFechTotl = new VentaFechaTotal();
        List<Venta>listVentas = new ArrayList<>();
        listVentas = ventaRepo.findByFechaVenta(fechaVenta);
        for(Venta venta:listVentas){
            sumaToriaTotal = sumaToriaTotal + venta.getTotal();
        }
        ventaFechTotl.setListaVentasFecha(listVentas);
        ventaFechTotl.setSumatoriaTotal(sumaToriaTotal);
        return ventaFechTotl;
        
    }

}

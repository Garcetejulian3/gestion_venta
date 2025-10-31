package com.gestion_ventas.gestion_ventas.controllers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gestion_ventas.gestion_ventas.dto.VentaFechaTotal;
import com.gestion_ventas.gestion_ventas.models.Producto;
import com.gestion_ventas.gestion_ventas.models.Venta;
import com.gestion_ventas.gestion_ventas.services.ProductoService;
import com.gestion_ventas.gestion_ventas.services.VentaService;



@RestController
public class VentaController {

    @Autowired
    VentaService ventaServis;

    @Autowired
    ProductoService productoServi;

    @PostMapping("/ventas/crear")
    public String saveVentas(@RequestBody Venta venta) {
        ventaServis.saveVenta(venta);  
        return "La Venta se guardo correctamente";
    }

    @GetMapping("/ventas")
    public List<Venta> traerVentas() {
        List<Venta> listaVentas = new ArrayList<>();
        listaVentas = ventaServis.getVentas();
        return listaVentas;
    }
    
    @GetMapping("/ventas/{codigo_venta}")
    public Venta findVentaById(@PathVariable Long codigo_venta) {
        Venta venta = ventaServis.findVentaById(codigo_venta);
        return venta;
    }

    @DeleteMapping("/ventas/eliminacion/{codigo_venta}")
    public String deleteVenta(@PathVariable Long codigo_venta){
        ventaServis.deleteVenta(codigo_venta);
        return "La Venta con ID: " + codigo_venta + " Se elimino correctamente";
    }

    @PutMapping("/ventas/editar")
    public String editVentas(@RequestBody Venta venta) {
        ventaServis.editVenta(venta);
        return "El Venta se edito correctamente";
    }

    @GetMapping("/ventas/productos/{codigo_venta}")
    public List<Producto> listaProductosVenta(@PathVariable Long codigo_venta) {
        List<Producto> listaProducto = new ArrayList<>();
        listaProducto = productoServi.listaProductosVenta(codigo_venta);
        return listaProducto;
    }

    @GetMapping("/ventas/fecha/{fechaVenta}")
    public VentaFechaTotal obtenerFechaTotal(@PathVariable LocalDate fechaVenta) {
        VentaFechaTotal ventFechTotal = ventaServis.obtenerFechaTotal(fechaVenta);
        return ventFechTotal;
    }
    
    
}

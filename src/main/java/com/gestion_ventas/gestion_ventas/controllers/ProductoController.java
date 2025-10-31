package com.gestion_ventas.gestion_ventas.controllers;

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

import com.gestion_ventas.gestion_ventas.models.Producto;
import com.gestion_ventas.gestion_ventas.services.ProductoService;



@RestController
public class ProductoController {

    @Autowired
    ProductoService productoServis;

    @PostMapping("/producto/crear")
    public String saveProducto(@RequestBody Producto producto) {
        productoServis.saveProducto(producto);  
        return "El producto: " + producto.getNombre() + " Se guardo correctamente";
    }

    @GetMapping("/producto")
    public List<Producto> traerProducto() {
        List<Producto> listaProducto = new ArrayList<>();
        listaProducto = productoServis.getProductos();
        return listaProducto;
    }
    
    @GetMapping("/producto/{codigo_producto}")
    public Producto findProductoById(@PathVariable Long codigo_producto) {
        Producto producto = productoServis.findProductoById(codigo_producto);
        return producto;
    }

    @DeleteMapping("/producto/eliminacion/{codigo_producto}")
    public String deleteProducto(@PathVariable Long codigo_producto){
        productoServis.deleteProducto(codigo_producto);
        return "El producto con ID: " + codigo_producto + " Se elimino correctamente";
    }

    @PutMapping("/producto/editar")
    public String editProducto(@RequestBody Producto producto) {
        productoServis.editProducto(producto);
        return "El producto: " + producto.getNombre() + " Se edito correctamente";
    }

    @GetMapping("/producto/falta_stock/{cantidadDisponible}")
    public List<Producto> getCantidadDisponible(@PathVariable Double cantidadDisponible) {
        List<Producto> listaProductoDisponible = new ArrayList<>();
        listaProductoDisponible = productoServis.listaProdcutosEspecifica(cantidadDisponible);
        return listaProductoDisponible;
    }
    
    

}

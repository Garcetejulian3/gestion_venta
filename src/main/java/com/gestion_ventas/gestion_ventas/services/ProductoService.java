package com.gestion_ventas.gestion_ventas.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gestion_ventas.gestion_ventas.models.DetalleVenta;
import com.gestion_ventas.gestion_ventas.models.Producto;
import com.gestion_ventas.gestion_ventas.models.Venta;
import com.gestion_ventas.gestion_ventas.repository.IProductoRepository;
import com.gestion_ventas.gestion_ventas.repository.IVentaRepository;
import com.gestion_ventas.gestion_ventas.services.impl.IProductoService;
@Service
public class ProductoService implements IProductoService{

    @Autowired
    IProductoRepository productoRepo;

    @Autowired
    IVentaRepository ventaRepo;

    @Override
    public void saveProducto(Producto producto) {
        productoRepo.save(producto);
    }

    @Override
    public List<Producto> getProductos() {
        List<Producto> listaProductos = productoRepo.findAll();
        return listaProductos;
    }

    @Override
    public Producto findProductoById(Long codigo_producto) {
        Producto producto = productoRepo.findById(codigo_producto).orElse(null);
        return producto;
    }

    @Override
    public void deleteProducto(Long codigo_producto) {
        productoRepo.deleteById(codigo_producto);
    }

    @Override
    public void editProducto(Producto producto) {
        productoRepo.save(producto);
    }

    @Override
    public List<Producto> listaProdcutosEspecifica(Double cantidadDisponible) {
        return productoRepo.findByCantidadDisponibleLessThanEqual(cantidadDisponible);
    }

    @Override
    public List<Producto> listaProductosVenta(Long codigo_venta) {
        Venta ventaBD = ventaRepo.findById(codigo_venta).orElse(null);
        List<DetalleVenta> detalleProductos = ventaBD.getDetalleVentas();
        List<Producto>listaProVentaID = new ArrayList<>();
        for(DetalleVenta ventaProd:detalleProductos){
            listaProVentaID.add( ventaProd.getUnProducto());
        }
        return listaProVentaID;
    }

}

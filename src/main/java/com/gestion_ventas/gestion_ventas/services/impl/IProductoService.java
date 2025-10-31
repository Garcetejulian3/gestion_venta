package com.gestion_ventas.gestion_ventas.services.impl;

import java.util.List;

import com.gestion_ventas.gestion_ventas.models.Producto;

public interface IProductoService {

    // metodo para guardar
    public void saveProducto(Producto producto);
    // metodo para traer todos de la base de datos
    public List<Producto> getProductos();
    // metodo para traer por id
    public Producto findProductoById(Long codigo_producto);
    // metodo para eliminar
    public void deleteProducto(Long codigo_producto);
    // metodo para editar
    public void editProducto(Producto producto);
    // obtener todos los productos a determinado numero 
    public List<Producto> listaProdcutosEspecifica(Double cantidadDisponible);
    // obtener lista de productos de una determinada venta 
    public List<Producto> listaProductosVenta(Long codigo_venta);
}

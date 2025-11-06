package com.warehouse.graphic_interface_warehouse_manager2;

import com.warehouse.business_logic.objects.Producto;

import java.util.HashMap;

public class GestorProducto {
    static HashMap <String, Producto> productos = new HashMap<>();
    public void añadirProducto(Producto producto){
        productos.put(producto.getCodigo(), producto);
    }
}

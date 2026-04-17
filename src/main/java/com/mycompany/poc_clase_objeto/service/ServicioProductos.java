package com.mycompany.poc_clase_objeto.service;

import com.mycompany.poc_clase_objeto.model.Producto;
import java.util.ArrayList;
import java.util.List;

public class ServicioProductos {

    private static ServicioProductos instance;

    private static List<Producto> productos = new ArrayList();

    private ServicioProductos() {
    }

    public static ServicioProductos getInstance() {
        if (instance == null) {
            instance = new ServicioProductos();
        }

        return instance;
    }

    public static List<Producto> getProductos() {
        return productos;
    }

    public static void addProducto(Producto producto) {
        productos.add(producto);
    }

    public static boolean removeProducto(int id) {
        return productos.removeIf(p -> p.getId() == id);
    }

    public static int contarProductos() {
        return productos.size();
    }

}

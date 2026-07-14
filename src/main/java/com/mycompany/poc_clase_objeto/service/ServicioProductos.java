package com.mycompany.poc_clase_objeto.service;

import com.mycompany.poc_clase_objeto.model.Producto;
import java.util.ArrayList;
import java.util.List;

public class ServicioProductos {

    private static ServicioProductos instance;

    private static List<Producto> productos = new ArrayList<>();

    public static void eliminarProducto(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private ServicioProductos() {
    }

    public static ServicioProductos getInstance() {
        if (instance == null) {
            instance = new ServicioProductos();
        }

        return instance;
    }

    public Producto getProducto(int id) {
        return productos.stream()
                .filter(obj -> obj.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Producto> getProductos() {
        return List.copyOf(productos);
    }

    public boolean existeProducto(int id) {
        return productos.stream().anyMatch(p -> p.getId() == id);
    }

    public boolean actualizarProducto(Producto producto) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getId() == producto.getId()) {
                productos.set(i, producto);
                return true;
            }
        }
        return false;
    }
    
    /* LAMBDAS
    public boolean actualizarProducto(Producto producto) {
    return productos.stream()
            .filter(p -> p.getId() == producto.getId())
            .findFirst()
            .map(p -> {
                int index = productos.indexOf(p);
                productos.set(index, producto);
                return true;
            })
            .orElse(false);
}*/

    public void addProducto(Producto producto) {
        productos.add(producto);
    }

    public boolean removeProducto(int id) {
        return productos.removeIf(p -> p.getId() == id);
    }

    public int contarProductos() {
        return productos.size();
    }

}

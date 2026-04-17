package com.mycompany.poc_clase_objeto.model;

import com.mycompany.poc_clase_objeto.service.ServicioCanastaCompras;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CanastaCompras {

    private int id;
    private String cliente;
    private List<Producto> productos;
    private LocalDateTime fecha;

    public CanastaCompras(String cliente) {
        this.cliente = cliente;
        this.id = ServicioCanastaCompras.getNextId();
        this.productos = new ArrayList<>();
        this.fecha = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
    }

    public float calcularTotal() {
        float total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    public int contarProductos() {
        return productos.size();
    }

    @Override
    public String toString() {
        return "CanastaCompras{" + "id=" + id + ", cliente=" + cliente + ", productos=" + productos + ", fecha=" + fecha + '}';
    }

}

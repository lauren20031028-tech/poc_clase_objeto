package com.mycompany.poc_clase_objeto.model;

import java.time.LocalDateTime;

public class Producto {

    private int id;
    private String nombre;
    private String lote;
    private double precio;
    private LocalDateTime fechaVencimiento;

    public Producto(int id, String nombre, String lote, double precio, LocalDateTime fechaVencimiento) {
        this.id = id;
        this.nombre = nombre;
        this.lote = lote;
        this.precio = precio;
        this.fechaVencimiento = fechaVencimiento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public LocalDateTime getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDateTime fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", lote='" + lote + '\'' +
                ", precio=" + precio +
                ", fechaVencimiento=" + fechaVencimiento +
                '}';
    }
}

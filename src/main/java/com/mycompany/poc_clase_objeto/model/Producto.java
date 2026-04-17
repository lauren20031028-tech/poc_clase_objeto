/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poc_clase_objeto.model;

import java.time.LocalDateTime;

/**
 *
 * @author lauren.ortiz
 */
public class Producto {

    private int id;
    private String nombre;
    private String lote;
    private float precio;
    private LocalDateTime fechaVencimiento;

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

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public LocalDateTime getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDateTime fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    
    
@Override
public String toString(){
    return "Producto"+
            "Id:"+id+
            ",Nombre:"+nombre+'\''+
            ",Lote:"+lote+'\''+
            "Precio:"+precio+
            ", Fecha de vencimiendo:"+fechaVencimiento;
}

}

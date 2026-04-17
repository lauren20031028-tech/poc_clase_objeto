/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.poc_clase_objeto;

import com.mycompany.poc_clase_objeto.model.CanastaCompras;
import com.mycompany.poc_clase_objeto.model.Producto;
import com.mycompany.poc_clase_objeto.service.ServicioCanastaCompras;
import com.mycompany.poc_clase_objeto.service.ServicioProductos;
import com.mycompany.poc_clase_objeto.view.GUIPrincipal;
import java.time.LocalDateTime;

/**
 *
 * @author lauren.ortiz
 */
public class POC_Clase_Objeto {

    public static void main(String[] args) {
        GUIPrincipal gui;
        gui = new GUIPrincipal();
        
        gui.setVisible(true);
        /*
        Producto p1, p2, p3, p4, p5, p6;
        p1 = new Producto();
        p2 = new Producto();
        p3 = new Producto();
        p4 = new Producto();
        p5 = new Producto();
        p6 = new Producto();

        p1.setId(1111);
        p1.setNombre("Sombras");
        p1.setLote("lote1");
        p1.setFechaVencimiento(LocalDateTime.of(2026, 10, 1, 10, 15));
        p1.setPrecio((float) 5500);
        System.out.println(p1);

        p2.setId(1112);
        p2.setNombre("Labial");
        p2.setLote("lote2");
        p2.setFechaVencimiento(LocalDateTime.of(2026, 11, 11, 10, 15));
        p2.setPrecio((float) 6500);
        System.out.println(p2);

        p3.setId(11124);
        p3.setNombre("Rubor");
        p3.setLote("lote23");
        p3.setFechaVencimiento(LocalDateTime.of(2026, 11, 16, 10, 15, 1));
        p3.setPrecio((float) 8500);
        System.out.println(p3);

        p4.setId(111243);
        p4.setNombre("Pestañina");
        p4.setLote("lote222");
        p4.setFechaVencimiento(LocalDateTime.of(2026, 11, 1, 10, 15, 1));
        p4.setPrecio((float) 10500);
        System.out.println(p4);

        p5.setId(111222);
        p5.setNombre("Encrespador de pestañas");
        p5.setLote("lote233");
        p5.setFechaVencimiento(LocalDateTime.of(2026, 11, 1, 10, 15, 1));
        p5.setPrecio((float) 12500);
        System.out.println(p5);

        p6.setId(1112);
        p6.setNombre("Base");
        p6.setLote("lote2333");
        p6.setFechaVencimiento(LocalDateTime.of(2026, 11, 6, 10, 15, 1));
        p6.setPrecio((float) 50500);
        System.out.println(p6);

        ServicioProductos.addProducto(p1);
        ServicioProductos.addProducto(p2);
        ServicioProductos.addProducto(p3);
        ServicioProductos.addProducto(p4);
        ServicioProductos.addProducto(p5);
        ServicioProductos.addProducto(p6);

        //System.out.println("Numero de Productos = "+ServicioProductos.contarProductos());
        //ServicioProductos.removeProducto(p1.getId());
        System.out.println("Numero de Productos = " + ServicioProductos.contarProductos());

        CanastaCompras c1 = new CanastaCompras("Lauren");
        CanastaCompras c2 = new CanastaCompras("Maria");
        CanastaCompras c3 = new CanastaCompras("Sofia");

        ServicioCanastaCompras.addCanastaCompras(c1);
        ServicioCanastaCompras.addCanastaCompras(c2);
        ServicioCanastaCompras.addCanastaCompras(c3);
        
        c1.agregarProducto(p1);
        c1.agregarProducto(p3);
        
        c2.agregarProducto(p2);
        c2.agregarProducto(p3);
        

        System.out.println("Numero de canastas = " + ServicioCanastaCompras.contarCanastaCompras());
         */
    }

}

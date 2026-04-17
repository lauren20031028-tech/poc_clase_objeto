package com.mycompany.poc_clase_objeto.service;

import com.mycompany.poc_clase_objeto.model.CanastaCompras;
import java.util.ArrayList;
import java.util.List;

public class ServicioCanastaCompras {

    private static List<CanastaCompras> canastasCompras = new ArrayList<>();
    private static int nextId = 0;

    public static int getNextId() {
        return ++nextId;
    }

    public static List<CanastaCompras> getCanastasCompras() {
        return canastasCompras;
    }

    public static void addCanastaCompras(CanastaCompras canastaCompras) {
        canastasCompras.add(canastaCompras);
    }

    public static boolean removeCanastaCompras(int id) {
        return canastasCompras.removeIf(c -> c.getId() == id);
    }

    public static int contarCanastaCompras() {
        return canastasCompras.size();
    }
}

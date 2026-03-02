package com.example;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // 1️⃣ INSTANCIACIÓN SEGURA
        CamionDeReparto camion = new CamionDeReparto("CAM001", 100, 5000, true);
        BuqueCarga buque = new BuqueCarga("BUQ001", 100, 20000, 50);

        // 2️⃣ PRUEBA DE FUEGO (VALIDACIÓN)
        camion.setCombustible(-20);
        System.out.println("Combustible camion después de setCombustible(-20): "
                + camion.getCombustible());

        // 3️⃣ DEMOSTRACIÓN DE POLIMORFISMO
        ArrayList<Transporte> flota = new ArrayList<>();

        flota.add(camion);
        flota.add(buque);

        // Ambos viajan 100 km
        for (Transporte t : flota) {
            t.viajar(100);
        }

        // Mostrar combustible después del viaje
        System.out.println("\nDespués de viajar 100km:");

        for (Transporte t : flota) {
            System.out.println("ID: " + t.getIdTransporte() +
                    " | Combustible restante: " + t.getCombustible());
        }
    }
}
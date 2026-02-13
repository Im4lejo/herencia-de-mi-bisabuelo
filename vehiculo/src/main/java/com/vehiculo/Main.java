package com.vehiculo;

public class Main {
    public static void main(String[] args) {
        Automovil carro = new Automovil("iDK 90k", "negro", "deportivo");
        carro.mostrarInfoAutomovil();
        carro.setColorCarro("gris");
        System.out.println(" Nuevo color: " +carro.getColorCarro());
    }
}   
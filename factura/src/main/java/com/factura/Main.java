package com.factura;

public class Main {
    public static void main(String[] args) {
        Factura factura = new Factura (1000);
        System.out.println("Total con impuesto: " + factura.calculcarTotalConImpuesto());
    }
}
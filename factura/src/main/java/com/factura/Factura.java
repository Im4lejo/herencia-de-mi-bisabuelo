package com.factura;

public class Factura {
    private double total;
    public Factura (double total){
        this.total = total;
    }
    public double calculcarTotalConImpuesto(){
        double impuesto = calcularImpuestoInterno();
        return total + impuesto;
    }
    private double calcularImpuestoInterno(){
        return 0.12 * total;
    }
}

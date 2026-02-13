package com.vehiculo;

public class Vehiculo {
    private String placa;
    private String tipoAuto;
    private String colorCarro;
    public Vehiculo (String placa, String tipoAuto, String colorCarro){
        this.tipoAuto = tipoAuto;
        this.placa = placa;
        this.colorCarro = colorCarro;
    }
    public String getPlaca(){
        return placa;
    }
    public String getTipoAuto(){
        return tipoAuto;
    }
    public String getColorCarro(){
        return colorCarro;
    }
    public void setPlaca(String placa){
        this.placa = placa;
    }    
    public void setColorCarro(String colorCarro){
        this.colorCarro = colorCarro;
    }
    public void setTipoAuto(String tipoAuto){
        this.tipoAuto = tipoAuto;
    }    
    protected void obtenerInfoVehiculo (){
        System.out.println(" Placa del carro: " + getPlaca() + " \n color del carro: " + getColorCarro()+ "\n tipo de carro: " + getTipoAuto() );
    }
}

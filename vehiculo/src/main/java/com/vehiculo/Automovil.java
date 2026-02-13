package com.vehiculo;

public class Automovil extends Vehiculo {
        public Automovil (String placa, String colorCarro , String tipoCarro){
            super(placa, tipoCarro, colorCarro);
        }
        public void mostrarInfoAutomovil(){
            obtenerInfoVehiculo();
        }
}

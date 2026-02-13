package com.herencia;

public class Main {
    public static void main(String[] args) {
        Account cuentap1 =new Account() ;
        cuentap1.name = "luis";
        cuentap1.imprimirDatos();
        Pasajero pasajero1 =  new Pasajero();
        pasajero1.name = "luisa";
        pasajero1.email = "elquequierapeldelsutiempoquelopieldan@gmail.com";
        pasajero1.imprimirDatos();
    }           
        
}
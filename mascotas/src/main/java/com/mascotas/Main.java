package com.mascotas;

public class Main {
    public static void main(String[] args) {
        Dog perro1 =  new Dog(10, "perro","negro","nose",10);
        System.out.println(perro1.getName());
        perro1.setName("otroperro");
        System.out.println(perro1.getName());
    }       
}
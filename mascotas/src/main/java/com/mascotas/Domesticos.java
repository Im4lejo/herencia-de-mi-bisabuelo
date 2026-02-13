package com.mascotas;

public class Domesticos {
    private int id;
    private String name;
    private String color;
    private String race;
    private int height;
    public Domesticos (int id, String name, String color, String race, int height){
        this.name = name;
        this.id = id;
        this.color = color;
        this.race = race;
        this.height = height;
    }
    public int getId (){
        return id;
    }
    public String getName (){
        return name;
    }
    public int getHeight (){
        return height;
    }
    public String getRace (){
        return race;
    }
    public String getColor(){
        return color;
    }
    public void imprimirDatos(){
        System.out.println("id: " + id + ", name: " + name + ", color: " + color + ", race: " + race + ", height" + height);
    }   
    public void setName(String name){
        this.name = name;
    }
}

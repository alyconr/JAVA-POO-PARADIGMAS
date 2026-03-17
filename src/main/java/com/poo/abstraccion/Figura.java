package com.poo.abstraccion;

public abstract class Figura {

    protected String nombre;

    // constructor

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    // metodo get para el nombre de la figura
    public String getNombre() {
        return nombre;
    }

    // metodo abstracto para calcular el area de la figura
    public abstract double calcularArea();

    // metodo abstrsto para mostrar informacion de la figura
    public  void mostrarInformacion(){
        System.out.println("Nombre de la figura: " + nombre);
        System.out.println("Area de la figura: " + calcularArea());
    };

}

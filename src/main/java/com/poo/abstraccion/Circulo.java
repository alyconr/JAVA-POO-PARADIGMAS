package com.poo.abstraccion;

public class Circulo extends Figura {

    // atributo para el radio del circulo
    private double radio;

    // constructor
    public Circulo(String nombre, double radio) {
        super(nombre); // llama al constructor de la clase padre (Figura) para inicializar el nombre
        this.radio = radio;
    }

    // metodo para calcular el area del circulo
    @Override // indica que este metodo es una implementacion del metodo abstracto definido en la clase padre (Figura)
    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2); // area = pi * r^2
    }
    
}

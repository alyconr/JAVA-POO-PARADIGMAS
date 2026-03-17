package com.poo.abstraccion;

public class Rectangulo extends Figura  {
    private double base;
    private double altura;

    // constructor
    public Rectangulo(String nombre, double base, double altura) {
        super(nombre); // llama al constructor de la clase padre (Figura) para inicializar el nombre
        this.base = base;
        this.altura = altura;
    }

    // metodo para calcular el area del rectangulo
    @Override // indica que este metodo es una implementacion del metodo abstracto definido en la clase padre (Figura)
    public double calcularArea() {
        return base * altura; // area = base * altura
    }
    
}

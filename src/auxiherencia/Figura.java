/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxiherencia;

/**
 *
 * @author ADRIAN
 */
public abstract class Figura {
    protected String color;

    public Figura(String color) {
        this.color = color;
    }

    public abstract double obtenerArea();

    public void mostrar() {
        System.out.println("Color: " + color);
        System.out.println("Area: " + obtenerArea());
    }

    public String getColor() {
        return color;
    }
}
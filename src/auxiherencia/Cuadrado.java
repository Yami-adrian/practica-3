/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxiherencia;

/**
 *
 * @author ADRIAN
 */
public class Cuadrado extends Figura {
    private int lado;

    public Cuadrado(String color, int lado) {
        super(color);
        this.lado = lado;
    }

    public double obtenerArea() {
        return lado * lado;
    }
}

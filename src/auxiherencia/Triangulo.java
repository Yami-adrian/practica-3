/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxiherencia;

/**
 *
 * @author ADRIAN
 */
public class Triangulo extends Figura {
    private int lado1, lado2, lado3;

    public Triangulo(String color, int l1, int l2, int l3) {
        super(color);
        this.lado1 = l1;
        this.lado2 = l2;
        this.lado3 = l3;
    }

    public double obtenerArea() {
        int s = (lado1 + lado2 + lado3) / 2;
        return Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
    }
}

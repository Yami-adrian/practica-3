/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxiherencia;

/**
 *
 * @author ADRIAN
 */
public class Redondo extends Figura {
    private int radio;

    public Redondo(String color, int radio) {
        super(color);
        this.radio = radio;
    }

    public double obtenerArea() {
        return Math.PI * radio * radio;
    }
}

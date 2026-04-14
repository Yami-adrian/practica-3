/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxiherencia;

/**
 *
 * @author ADRIAN
 */
public class Persona {
    protected String nombre;
    protected int carnet,edad;
    public Persona(String nombre, int carnet, int edad) {
        this.nombre = nombre;
        this.carnet = carnet;
        this.edad = edad;
    }public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Carnet: " + carnet);
        System.out.println("Edad: " + edad);
    }public int getEdad() {
        return edad;
    }
}

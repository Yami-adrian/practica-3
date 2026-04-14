/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxiherencia;

/**
 *
 * @author ADRIAN
 */
public class Docente extends Persona{
    private int antiguedad;
    private double sueldo;
    public Docente(String nombre, int carnet, int edad, int antiguedad, double sueldo) {
        super(nombre, carnet, edad);
        this.antiguedad = antiguedad;
        this.sueldo = sueldo;
    }public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Antiguedad: " + antiguedad + " años");
        System.out.println("Sueldo: Q" + sueldo);
        System.out.println("------------------------");
    }
}

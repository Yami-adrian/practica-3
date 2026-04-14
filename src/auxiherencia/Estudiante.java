/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxiherencia;

/**
 *
 * @author ADRIAN
 */
public class Estudiante extends Persona{
    private int matricula;
    private String carrera;
    public Estudiante(String nombre, int carnet, int edad, int matricula, String carrera) {
        super(nombre, carnet, edad);
        this.matricula = matricula;
        this.carrera = carrera;
    }public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Matricula: " + matricula);
        System.out.println("Carrera: " + carrera);
        System.out.println("------------------------");
    }public String getCarrera() {
        return carrera;
    }public static boolean mismaCarrera(Estudiante e1, Estudiante e2) {
        return e1.carrera.equalsIgnoreCase(e2.carrera);
    }
}

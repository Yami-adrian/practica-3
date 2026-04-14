/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxiherencia;

/**
 *
 * @author ADRIAN
 */
public class eje3 {
    public static void main(String[] args) {
        System.out.println("=== PARTE B: Instanciar 2 estudiantes y 1 docente ===\n");
        Estudiante estudiante1 = new Estudiante("Maria Gonzalez", 2024001, 20, 12345, "Ingenieria en Sistemas");
        Estudiante estudiante2 = new Estudiante("Carlos Perez", 2024002, 22, 12346, "Administracion de Empresas");
        Docente docente1 = new Docente("Dr. Juan Martinez", 1985001, 45, 15, 12500.50);
        System.out.println("--- Datos del Estudiante 1 ---");
        estudiante1.mostrarDatos();
        System.out.println("--- Datos del Estudiante 2 ---");
        estudiante2.mostrarDatos();
        System.out.println("--- Datos del Docente ---");
        docente1.mostrarDatos();
        System.out.println("\n=== PARTE C: Verificar misma edad con el docente ===\n");
        if (estudiante1.getEdad() == docente1.getEdad()) {
            System.out.println(estudiante1.nombre + " tiene la misma edad que el docente (" + estudiante1.getEdad() + " años)");
        } else {
            System.out.println(estudiante1.nombre + " NO tiene la misma edad que el docente");
            System.out.println("  (Edad de " + estudiante1.nombre + ": " + estudiante1.getEdad() + ", Edad del docente: " + docente1.getEdad() + ")");
        }if (estudiante2.getEdad() == docente1.getEdad()) {
            System.out.println(estudiante2.nombre + " tiene la misma edad que el docente (" + estudiante2.getEdad() + " años)");
        } else {
            System.out.println(estudiante2.nombre + " NO tiene la misma edad que el docente");
            System.out.println("  (Edad de " + estudiante2.nombre + ": " + estudiante2.getEdad() +  ", Edad del docente: " + docente1.getEdad() + ")");
        }System.out.println("\n=== PARTE D: Verificar si dos estudiantes estan en la misma carrera ===\n");
        if (Estudiante.mismaCarrera(estudiante1, estudiante2)) {
            System.out.println(estudiante1.nombre + " y " + estudiante2.nombre + " estan en la misma carrera: " + estudiante1.getCarrera());
        } else {
            System.out.println(estudiante1.nombre + " (" + estudiante1.getCarrera() + ") y " + estudiante2.nombre + " (" + estudiante2.getCarrera() + ") NO estan en la misma carrera");
        }Estudiante estudiante3 = new Estudiante("Ana Lopez", 2024003, 21, 12347, "Ingenieria en Sistemas");
        if (Estudiante.mismaCarrera(estudiante1, estudiante3)) {
            System.out.println(estudiante1.nombre + " y " + estudiante3.nombre + " estan en la misma carrera: " + estudiante1.getCarrera());
        }
    }
}

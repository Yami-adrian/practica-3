/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eje3;

import java.util.Scanner;

/**
 *
 * @author ADRIAN
 */
public class principal {
     public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        System.out.println("Ingrese a, b, c:");
        double a = leer.nextDouble();
        double b = leer.nextDouble();
        double c = leer.nextDouble();
        EcuacionCuadratica ecu = new EcuacionCuadratica(a, b, c);
        double discriminante = ecu.getDiscriminante();
        if (discriminante > 0) {
            System.out.println("La ecuacion tiene dos raices "+ ecu.getRaiz1() + " y " + ecu.getRaiz2());
        } else if (discriminante == 0) {
            System.out.println("La ecuacion tiene una raiz "+ecu.getRaiz1());
        } else {
            System.out.println("La ecuacion no tiene raices reales");
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eje2;

import java.util.Scanner;

/**
 *
 * @author ADRIAN
 */
public class Test {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Ingrese a, b, c, d, e, f:");
        double a = leer.nextDouble();
        double b = leer.nextDouble();
        double c = leer.nextDouble();
        double d = leer.nextDouble();
        double e = leer.nextDouble();
        double f = leer.nextDouble();
        EcuacionLineal ecu = new EcuacionLineal(a, b, c, d, e, f);
        if (ecu.tieneSolucion()) {
            System.out.println("x = " + ecu.getX() +", y = " + ecu.getY());
        } else {
            System.out.println("La ecuacion no tiene solucion");
        }
    }
}
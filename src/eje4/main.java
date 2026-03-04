/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eje4;

import java.util.Scanner;

/**
 *
 * @author ADRIAN
 */
public class main {
    public static void main(String[] args) {
        Scanner leer= new Scanner(System.in);
        double[] numeros = new double[10];
        System.out.println("Ingrese 10 numeros:");
        for (int i=0;i<numeros.length;i++) {
            numeros[i] = leer.nextDouble();
        }Estadistica est = new Estadistica(numeros);
        System.out.printf("El promedio es %.2f\n", est.promedio());
        System.out.printf("La desviacion estandar es %.5f\n", est.desviacion());
    }
}

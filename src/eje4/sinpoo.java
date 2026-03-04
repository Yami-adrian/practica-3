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
public class sinpoo {
    public static double promedio(double[] datos) {
        double suma = 0;
        for (int i = 0; i < datos.length; i++) {
            suma += datos[i];
        }return suma / datos.length;
    }public static double desviacion(double[] datos) {
        double prom = promedio(datos);
        double suma = 0;
        for (int i = 0; i < datos.length; i++) {
            suma+= Math.pow(datos[i] - prom, 2);
        }return Math.sqrt(suma / (datos.length - 1));
    }public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        double[] numeros=new double[10];
        for(int i=0;i<numeros.length;i++) {
            numeros[i]=leer.nextDouble();
        }System.out.printf("El promedio es %.2f\n", promedio(numeros));
        System.out.printf("La desviacion estandar es %.5f\n", desviacion(numeros));
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eje1;

import java.util.Random;

/**
 *
 * @author ADRIAN
 */
public class Inicio {
    public static void main(String[] args) {
        int n = 100000;
        int[] numeros = new int[n];
        Random r = new Random();
        for (int i = 0; i < n; i++) {
            numeros[i] = r.nextInt(1000000);
        }Cronometro c = new Cronometro();
        c.inicia();
        for (int i = 0; i < numeros.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < numeros.length; j++) {
                if (numeros[j] < numeros[min]) {
                    min = j;
                }
            }int aux = numeros[i];
            numeros[i] = numeros[min];
            numeros[min] = aux;
        }c.detener();
        System.out.println("Tiempo de ejecucion: " + c.lapsoDeTiempo() + " ms");
    }
}

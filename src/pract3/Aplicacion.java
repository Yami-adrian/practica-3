/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract3;

/**
 *
 * @author ADRIAN
 */
public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("=== JUEGO NORMAL (cualquier numero) ===");
        JuegoAdivinaNumero j1 = new JuegoAdivinaNumero(3);
        System.out.println("Estado inicial: " + j1.toString());
        j1.juega();
        System.out.println("=== JUEGO SOLO NUMEROS PARES ===");
        JuegoAdivinaPar j2 = new JuegoAdivinaPar(3);
        System.out.println("Estado inicial: " + j2.toString());
        j2.juega();
        System.out.println("=== JUEGO SOLO NUMEROS IMPARES ===");
        JuegoAdivinaImpar j3 = new JuegoAdivinaImpar(3);
        System.out.println("Estado inicial: " + j3.toString());
        j3.juega();
    }
}
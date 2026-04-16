/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract3;
import java.util.Scanner;
/**
 *
 * @author ADRIAN
 */
public class JuegoAdivinaNumero extends Juego {
    protected int numeroAdivinar;
    public JuegoAdivinaNumero(int vidas) {
        super(vidas);
    }public int validaNumero(int n) {
        if (n >= 0 && n <= 10) {
            return 1;
        } else {
            System.out.println("ERROR: Numero fuera del rango 0-10");
            return 0;
        }
    }protected void generarNumero() {
        numeroAdivinar = (int)(Math.random() * 11);
    }protected String getRangoValido() {
        return "0 y 10";
    }public void juega() {
        Scanner leer = new Scanner(System.in);
        reiniciaPartida();
        generarNumero();
        System.out.println(toString());
        while (true) {
            int intento;
            do {
                System.out.print("Adivina un numero entre " + getRangoValido() + ": ");
                intento = leer.nextInt();
                if (validaNumero(intento) == 0) {
                    System.out.println("Numero no valido. Intenta de nuevo.");
                }
            } while (validaNumero(intento) == 0);
            if (intento == numeroAdivinar) {
                System.out.println("Acertaste!");
                actualizaRecord();
                System.out.println(toString());
                break;
            } else {
                if (intento < numeroAdivinar) {
                    System.out.println("El numero es MAYOR que " + intento);
                } else {
                    System.out.println("El numero es MENOR que " + intento);
                }if (quitaVida() == 0) {
                    System.out.println("Has perdido. El numero era: " + numeroAdivinar);
                    System.out.println(toString());
                    break;
                }
            }
        }
    }public String toString() {
        return "JuegoAdivinaNumero [Vidas: " + getNumeroDeVidas() + ", Record: " + getRecord() +  "]";
    }
}

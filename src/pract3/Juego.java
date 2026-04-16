/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract3;

/**
 *
 * @author ADRIAN
 */
public class Juego {
    private int numeroDeVidas,record,vidasOriginales;
    public Juego(int vidas) {
        this.numeroDeVidas = vidas;
        this.vidasOriginales = vidas;
        this.record = 0;
    }public void reiniciaPartida() {
        this.numeroDeVidas = this.vidasOriginales;
        System.out.println("Partida reiniciada. Vidas: " + numeroDeVidas);
    }public void actualizaRecord() {
        record++;
        System.out.println("Record actualizado! Aciertos: " + record);
    }public int quitaVida() {
        numeroDeVidas--;
        if (numeroDeVidas > 0) {
            System.out.println("Te quedan " + numeroDeVidas + " vida(s).");
            return 1;
        } else {
            System.out.println("No te quedan vidas!");
            return 0;
        }
    }public int getNumeroDeVidas() {
        return numeroDeVidas;
    }public int getRecord() {
        return record;
    }public String toString() {
        return "Juego [Vidas: " + numeroDeVidas + ", Record: " + record + "]";
    }
}
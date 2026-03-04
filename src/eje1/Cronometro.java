/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eje1;

/**
 *
 * @author ADRIAN
 */
public class Cronometro {
    private int ini,fin;
    public Cronometro() {
        ini= (int) System.currentTimeMillis();
    }public void inicia() {
        ini= (int) System.currentTimeMillis();
    }public void detener() {
        fin= (int) System.currentTimeMillis();
    } public int lapsoDeTiempo() {
        return fin - ini;
    }
}

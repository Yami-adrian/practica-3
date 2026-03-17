/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxi;

/**
 *
 * @author ADRIAN
 */

public class videojuego {
    private String nom,plt;
    private int jdr;
    public videojuego() {
        nom="";
        plt="";
        jdr=0;
    }public videojuego(String n, String p, int j) {
        nom=n;
        plt=p;
        jdr=j;
    }public videojuego(String n, String p) {
        nom=n;
        plt=p;
        jdr=0;
    }public void agregarJugadores() {
        jdr+=1;
    }public void agregarJugadores(int c) {
        jdr+=c;
    }public void mostrarDatos() {
        System.out.println("Nombre: " + nom);
        System.out.println("Plataforma: " + plt);
        System.out.println("Jugadores: " + jdr);
        System.out.println("-------------------");
    }
}
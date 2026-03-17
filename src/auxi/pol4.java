/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxi;

import java.util.Scanner;

/**
 *
 * @author ADRIAN
 */
public class pol4 {
    public static void main(String[] args) {
        Scanner leer=new Scanner(System.in);
        videojuego v1 = new videojuego("FIFA", "PC", 2);
        videojuego v2 = new videojuego("Minecraft", "Xbox");
        v1.agregarJugadores();
        System.out.print("Ingrese cantidad de jugadores a agregar: ");
        int c=leer.nextInt();
        v2.agregarJugadores(c);
        v1.mostrarDatos();
        v2.mostrarDatos();
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxi;

/**
 *
 * @author ADRIAN
 */
public class eje5 {
    public static void main(String[] args) {
        Servidor s = new Servidor();
        s.agregarJugador("Adrian",120);
        s.agregarJugador("Gabo",65);
        s.agregarJugador("Angel",200);
        s.stacksDiamantes();
        s.jugadorMasDiamantes();
        s.totalDiamantes();
    }
}

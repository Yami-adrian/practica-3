/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxi;

/**
 *
 * @author ADRIAN
 */
public class pol5 {
    public static void main(String[] args) {
        String[] nombres = {"Luis", "Aracely"};
        int[] notas = {67, 89};
        Aula aula = new Aula("A1", 2, nombres, notas);
        aula.mostrarDatos();
        aula.mostrarDatos(1);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract3;

/**
 *
 * @author ADRIAN
 */
public class JuegoAdivinaPar extends JuegoAdivinaNumero {
    public JuegoAdivinaPar(int vidas) {
        super(vidas);
    }public int validaNumero(int n) {
        if (n >= 0 && n <= 10) {
            if (n % 2 == 0) {
                return 1;
            } else {
                System.out.println("ERROR: El numero debe ser PAR (0,2,4,6,8,10)");
                return 0;
            }
        } else {
            System.out.println("ERROR: Numero fuera del rango 0-10");
            return 0;
        }
    }protected void generarNumero() {
        int[] numerosPares = {0, 2, 4, 6, 8, 10};
        int indice = (int)(Math.random() * numerosPares.length);
        numeroAdivinar = numerosPares[indice];
    }protected String getRangoValido() {
        return "0,2,4,6,8,10 (numeros PARES)";
    }public String toString() {
        return "JuegoAdivinaPar [Vidas: " + getNumeroDeVidas() + ", Record: " + getRecord() + ", Tipo: Solo numeros pares]";
    }
}


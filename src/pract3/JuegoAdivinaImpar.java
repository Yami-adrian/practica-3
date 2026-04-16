/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract3;

/**
 *
 * @author ADRIAN
 */
public class JuegoAdivinaImpar extends JuegoAdivinaNumero {
    public JuegoAdivinaImpar(int vidas) {
        super(vidas);
    }public int validaNumero(int n) {
        if (n >= 0 && n <= 10) {
            if (n % 2 != 0) {
                return 1;
            } else {
                System.out.println("ERROR: El numero debe ser IMPAR (1,3,5,7,9)");
                return 0;
            }
        } else {
            System.out.println("ERROR: Numero fuera del rango 0-10");
            return 0;
        }
    }protected void generarNumero() {
        int[] numerosImpares = {1, 3, 5, 7, 9};
        int indice = (int)(Math.random() * numerosImpares.length);
        numeroAdivinar = numerosImpares[indice];
    }protected String getRangoValido() {
        return "1,3,5,7,9 (numeros IMPARES)";
    }public String toString() {
        return "JuegoAdivinaImpar [Vidas: " + getNumeroDeVidas() + ", Record: " + getRecord() + ", Tipo: Solo numeros impares]";
    }
}
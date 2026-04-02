/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract2;

/**
 *
 * @author ADRIAN
 */
public class eje1 {
    public static void main(String[] args) {
        MiPunto p1=new MiPunto();
        MiPunto p2=new MiPunto(10, 30.5);
        double d=p1.distancia(p2);
        System.out.println("Punto 1: ("+p1.getX()+","+p1.getY()+")");
        System.out.println("Punto 2: ("+p2.getX()+","+p2.getY()+")");
        System.out.println("Distancia: "+d);
    }
}

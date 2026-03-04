/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eje3;

/**
 *
 * @author ADRIAN
 */
public class EcuacionCuadratica {
     private double a,b,c;
    public EcuacionCuadratica(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }public double getDiscriminante() {
        return b * b - 4 * a * c;
    }public double getRaiz1() {
        double d = getDiscriminante();
        if (d < 0) {
            return 0;
        }return (-b + Math.sqrt(d)) / (2 * a);
    }public double getRaiz2() {
        double d = getDiscriminante();
        if (d < 0) {
            return 0;
        }return (-b - Math.sqrt(d)) / (2 * a);
    }
}

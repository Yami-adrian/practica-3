/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract2;

/**
 *
 * @author ADRIAN
 */
public class AlgebraVectorial {
    private double ax, ay, bx, by;
    public AlgebraVectorial() {
        ax = 0;
        ay = 0;
        bx = 0;
        by = 0;
    }public AlgebraVectorial(double ax, double ay, double bx, double by) {
        this.ax = ax;
        this.ay = ay;
        this.bx = bx;
        this.by = by;
    }public double productoPunto() {
        return ax * bx + ay * by;
    }public double magnitudA() {
        return Math.sqrt(ax * ax + ay * ay);
    }public double magnitudB() {
        return Math.sqrt(bx * bx + by * by);
    }public int perpendicular() {
        if (productoPunto()==0)return 1;
        return 0;
    }public int paralelo() {
        if(ax*by-ay*bx==0)return 1;
        return 0;
    }public double proyeccion() {
        return productoPunto()/(magnitudB()*magnitudB());
    }public double componente() {
        return productoPunto()/magnitudB();
    }
}

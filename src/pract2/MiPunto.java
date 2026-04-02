/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract2;

/**
 *
 * @author ADRIAN
 */
public class MiPunto {
    private double x,y;
    public MiPunto() {
        x = 0;
        y = 0;
    }public MiPunto(double x, double y) {
        this.x = x;
        this.y = y;
    }public double getX() {
        return x;
    }public double getY() {
        return y;
    }public double distancia(MiPunto p) {
        double dx=x-p.x;
        double dy=y-p.y;
        return Math.sqrt(dx*dx+dy*dy);
    }public double distancia(double x, double y) {
        double dx=this.x-x;
        double dy=this.y-y;
        return Math.sqrt(dx*dx+dy*dy);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract2;

/**
 *
 * @author ADRIAN
 */
public class Punto {
    private float x,y;
    public Punto(float x, float y){
        this.x=x;
        this.y=y;
    }public Punto suma(Punto o){
        float nx=this.x+o.x;
        float ny=this.y+o.y;
        return new Punto(nx,ny);
    }public String toString(){
        return "("+x+", "+y+")";
    }public static void main(String[] args) {
        Punto p1=new Punto(2,3);
        Punto p2=new Punto(4,5);
        Punto res=p1.suma(p2);
        System.out.println("Punto 1: "+p1);
        System.out.println("Punto 2: "+p2);
        System.out.println("Suma: "+res);
    }
}

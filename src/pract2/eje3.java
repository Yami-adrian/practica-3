/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract2;

/**
 *
 * @author ADRIAN
 */
public class eje3 {
    public static void main(String[] args) {
        Vector3D a=new Vector3D(2, 3, 4);
        Vector3D b=new Vector3D(1, 5, 2);
        Vector3D suma = a.suma(b);
        Vector3D escalar = a.escalar(2);
        Vector3D normal = a.normal();
        Vector3D cruz = a.productoVectorial(b);
        System.out.print("Vector A: ");
        a.mostrar();
        System.out.print("Vector B: ");
        b.mostrar();
        System.out.print("Suma A+B: ");
        suma.mostrar();
        System.out.print("A * 2: ");
        escalar.mostrar();
        System.out.println("Longitud de A: " + a.longitud());
        System.out.print("Normal de A: ");
        normal.mostrar();
        System.out.println("Producto escalar A·B: " + a.productoEscalar(b));
        System.out.print("Producto vectorial A x B: ");
        cruz.mostrar();
    }
}

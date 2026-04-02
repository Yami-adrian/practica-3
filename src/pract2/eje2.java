/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pract2;

/**
 *
 * @author ADRIAN
 */
public class eje2 {
    public static void main(String[] args) {
        AlgebraVectorial v = new AlgebraVectorial(2, 3, 4, 6);
        System.out.println("Producto punto: "+v.productoPunto());
        if(v.perpendicular() == 1){
            System.out.println("Vectores perpendiculares");
        }else{
            System.out.println("No son perpendiculares");
        }if(v.paralelo() == 1){
            System.out.println("Vectores paralelos");
        }else{
            System.out.println("No son paralelos");
        }System.out.println("Proyeccion de A sobre B: "+v.proyeccion());
        System.out.println("Componente de A en B: "+v.componente());
    }
}

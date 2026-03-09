/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxi;

/**
 *
 * @author ADRIAN
 */
public class Bus {
    private int ca,p,di;
    public Bus(int cap){
        this.ca=cap;
        p=0;
        di=0;
    }public void subirPasajeros(int x){
        if(p + x <= ca){
            p+=x;
        }else{
            System.out.println("No hay suficientes asientos");
        }
    }public void cobrarPasaje(){
        di=p* 150;
    }public int asientosDisponibles(){
        return ca-p;
    }public void mostrarDatos(){
        System.out.println("Pasajeros: " + p);
        System.out.println("Dinero recaudado: " + di + " centavos");
        System.out.println("Asientos disponibles: " + asientosDisponibles());
    }
}

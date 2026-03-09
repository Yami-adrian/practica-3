/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxi;

/**
 *
 * @author ADRIAN
 */
public class Servidor {
    private String[] jg=new String[10];
    private int[] dm=new int[10];
    private int c=0;
    public void agregarJugador(String nom, int d){
        if(c<10){
            jg[c]=nom;
            dm[c]=d;
            c++;
        }else{
            System.out.println("Servidor lleno");
        }
    }public void stacksDiamantes(){
        for(int i=0;i<c;i++){
            int stacks=dm[i]/64;
            System.out.println(jg[i] + " tiene " + stacks + " stacks");
        }
    }public void jugadorMasDiamantes(){
        int may=dm[0];
        String nomb=jg[0];
        for(int i=1;i<c;i++){
            if(dm[i]>may){
                may=dm[i];
                nomb=jg[i];
            }
        }System.out.println("Jugador con mas diamantes: " + nomb);
    }public void totalDiamantes(){
        int s=0;
        for(int i=0;i<c;i++){
            s+=dm[i];
        }System.out.println("Total de diamantes: " + s);
    }
}

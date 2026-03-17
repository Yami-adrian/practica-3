/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package auxi;

/**
 *
 * @author ADRIAN
 */
public class Aula {
    private String nomau;
    private int p;
    private String[] e;
    private int[] nt;
    public Aula(String nau, int p, String[] e, int[] nt) {
        this.nomau=nau;
        this.p=p;
        this.e=e;
        this.nt=nt;
    }public void mostrarDatos() {
        System.out.println("Aula: "+nomau);
        System.out.println("Piso: "+p);
        System.out.println("Estudiantes y notas:");
        for (int i=0;i<e.length;i++){
            System.out.println(e[i]+" - "+nt[i]);
        }System.out.println("----------------------");
    }public void mostrarDatos(int x) {
        System.out.println("Estado de estudiantes:");
        for(int i=0;i<e.length;i++){
            if(nt[i]>=51){
                System.out.println(e[i]+" - APROBADO");
            } else {
                System.out.println(e[i]+" - REPROBADO");
            }
        }System.out.println("----------------------");
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A06;
import java.util.Scanner;

/**
 *
 * @author ALUMNO
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        Hora h = new Hora();
        System.out.println("Establece una hora: ");
            int thora = sc.nextInt();
            h.setHora(thora);
        System.out.println("Establece una hora: ");
            int tmin = sc.nextInt();
            h.setMinuto(tmin);
        System.out.println("Establece una hora: ");        
            int tseg = sc.nextInt();
            h.setSegundo(tseg);
        
        System.out.println("Hora: " + h.getHor() +":"+ h.getMin() +":"+ h.getSeg());
    }
}

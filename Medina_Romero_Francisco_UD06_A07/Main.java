/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A07;

import java.util.Scanner;

/**
 *
 * @author ALUMNO
 */
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Texto t = new Texto(20);
        
        t.addFinal(teclado.nextLine());
        t.addPrincipio(teclado.nextLine());
        t.addFinal(teclado.nextLine());

        t.info();
    }
}

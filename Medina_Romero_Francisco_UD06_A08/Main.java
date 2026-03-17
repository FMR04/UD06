/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A08;
import java.util.Scanner;
/**
 *
 * @author ALUMNO
 */


public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Sintonizador sinto = new Sintonizador();

        System.out.println("Escribe Up, Down o Comprobar:");
        String opcion = teclado.nextLine();

        switch (opcion) {
            case "Up" -> {
                System.out.println("Intentando subir Mhz...");
                sinto.Up();
                System.out.println("Frecuencia actual: " + sinto.actual());
            }
            case "Down" -> {
                System.out.println("Intentando bajar Mhz...");
                sinto.Down();
                System.out.println("Frecuencia actual: " + sinto.actual());
            }
            case "Comprobar" -> {
                System.out.println("Frecuencia actual: " + sinto.actual());
            }
            default -> System.out.println("Opción no válida");
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A09;

import java.util.Scanner;

/**
 *
 * @author ALUMNO
 */
public class Main {

    public static void main(String[] args) {

        Bombilla bombilla1 = new Bombilla(false);
        Bombilla bombilla2 = new Bombilla(false);

        bombilla1.encender();

        mostrarEstado(bombilla1, bombilla2);

        Bombilla.cambiarInterruptor();
        mostrarEstado(bombilla1, bombilla2);

        Bombilla.cambiarInterruptor();
        mostrarEstado(bombilla1, bombilla2);
    }

    public static void mostrarEstado(Bombilla b1, Bombilla b2) {
        System.out.println("Bombilla 1: " + b1.estaEncendida());
        System.out.println("Bombilla 2: " + b2.estaEncendida());
        System.out.println("Interruptor general: " + Bombilla.getInterruptor());
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A09;

/**
 *
 * @author ALUMNO
 */
public class Bombilla{

    private static boolean interruptor = true;
    private boolean interruptorIndividual;

    public Bombilla(boolean estadoInicial) {
        this.interruptorIndividual = estadoInicial;
    }

    public void encender() {
        interruptorIndividual = true;
    }

    public void apagar() {
        interruptorIndividual = false;
    }

    public boolean estaEncendida() {
        return interruptorIndividual && interruptor;
    }

    public static void cambiarInterruptor() {
        interruptor = !interruptor;
    }

    public static boolean getInterruptor() {
        return interruptor;
    }
}

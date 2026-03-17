/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A05;

import java.util.Scanner;

/**
 *
 * @author ALUMNO
 */
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        CuentaCorriente Cuenta = new CuentaCorriente("03494227K", "Paco", 0);
        Gestor gestor = new Gestor ("Abel Garcia Garcia", 653053828, 14000);
        // Retiro
        System.out.println("¿Cuanto dinero deseas retirar?");
        int retiro = teclado.nextInt();
        Cuenta.retirarDinero(retiro);
        System.out.println("Total: " + Cuenta.mostrarSaldo());

        // Ingreso
        System.out.println("¿Cuanto dinero deseas ingresar?");
        int ingreso = teclado.nextInt();
        Cuenta.ingresarDinero(ingreso);

        // Información
        System.out.println("Total: " + Cuenta.mostrarSaldo());
        Cuenta.mostrarInformacion();
        
        //set
        CuentaCorriente.setNombreBanco("Ibercaja");
        //get
        System.out.println("Banco:" + CuentaCorriente.getNombreBanco());
    
    }
}

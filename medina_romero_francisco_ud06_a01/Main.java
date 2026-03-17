/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package medina_romero_francisco_ud06_a01;

import java.util.Scanner;

/**
 *
 * @author ALUMNO
 */
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
         CuentaCorriente Cuenta = new CuentaCorriente("03494227K", "Paco", 0);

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

 }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A07;

/**
 *
 * @author ALUMNO
 */
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Texto {

    private String cadena;
    private int longitudMaxima;
    private LocalDate fechaCreacion;
    private LocalDateTime fechaUltimaModificacion;

    // Constructor
    public Texto(int longitudMaxima) {
        this.longitudMaxima = longitudMaxima;
        this.cadena = "";
        this.fechaCreacion = LocalDate.now();
        this.fechaUltimaModificacion = LocalDateTime.now();
    }

    public void addPrincipio(char c) {
        if (cadena.length() < longitudMaxima) {
            cadena = c + cadena;
            fechaUltimaModificacion = LocalDateTime.now();
        }
    }

    //public void addFinal(char <c) {
       // if (cadena.length() < longitudMaxima) {
         //   cadena = cadena + c;
       //     fechaUltimaModificacion = LocalDateTime.now();
     //   }
   // }

    public void addPrincipio(String texto) {
        if (cadena.length() + texto.length() <= longitudMaxima) {
            cadena = texto + cadena;
            fechaUltimaModificacion = LocalDateTime.now();
        }
    }

    public void addFinal(String texto) {
        if (cadena.length() + texto.length() <= longitudMaxima) {
            cadena = cadena + texto;
            fechaUltimaModificacion = LocalDateTime.now();
        }
    }

    private boolean esVocal(char c) {
        char letra = Character.toLowerCase(c);
        return letra == 'a' || letra == 'e' || letra == 'i'
                || letra == 'o' || letra == 'u';
    }

    public int numVocales() {
        int contador = 0;
        for (int i = 0; i < cadena.length(); i++) {
            if (esVocal(cadena.charAt(i))) {
                contador++;
            }
        }
        return contador;
    }

    public void info() {
        System.out.println("Texto: " + cadena);
        System.out.println("Longitud máxima: " + longitudMaxima);
        System.out.println("Número de vocales: " + numVocales());
        System.out.println("Fecha de creación: " + fechaCreacion);
        System.out.println("Última modificación: " + fechaUltimaModificacion);
    }
}

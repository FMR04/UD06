/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_Personal;

/**
 *
 * @author ALUMNO
 */
public class Mecanico {
        private String nombre;
        private int tlf;
        private Especialidad especialidad;

        public enum Especialidad {
            FRENOS,
            HIDRAULICA,
            ELECTRICIDAD,
            MOTOR
        }

        public Mecanico(String nombre, int tlf, Especialidad especialidad){
            this.nombre = nombre;
            this.tlf = tlf;
            this.especialidad = especialidad;
        }
}

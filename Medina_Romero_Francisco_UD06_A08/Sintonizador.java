/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A08;

/**
 *
 * @author ALUMNO
 */
public class Sintonizador {
    private double min = 80;
    private double max = 108;
    private double value = 108;
    
    public  void Up(){
        value += 0.5;
        ComprobarRango();
    }
    
    public void Down(){
        value -= 0.5;
        ComprobarRango();
        
    }
    
    public void ComprobarRango(){
        if (value > max){
            value = 108;
            System.out.println("La frecuencia esta al maximo: " + value +"Mhz");
        } else if (value < min){
            value = 80;
            System.out.println("La frecuencia esta al minimo: " + value +"Mhz");
        }
    }
    
    public double actual(){
        return value;
    }
}

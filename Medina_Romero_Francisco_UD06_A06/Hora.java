/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A06;

/**
 *
 * @author ALUMNO
 */
public class Hora {
    private int hora;
    private int minuto;
    private int segundo;

    public void setHora(int valor) {
        if (0 <= hora && hora <= 23){
            this.hora = (byte) hora;
        } else {
            this.hora = 0;
        }
    }
    
    public void setMinuto(int minuto){
        if (0 <= minuto && minuto <= 59){
            this.minuto = (byte) hora;
        } else {
            this.minuto = 0;
        }
    }
    
    public void setSegundo(int segundo){
        if (0 <= segundo && segundo <= 23){
            this.segundo = (byte) segundo;
        } else {
            this.segundo = 0;
        }
    }
    
    public void aumentoSegundo(){
        segundo ++;
        if (segundo == 60){
            segundo = 0;
            minuto++;
                if (minuto == 60){
                    minuto = 0;
                    hora ++;
                }
                    if (hora == 24) {
                        hora = 0;
                    }
        }
    }
    
    
    public int getHor(){
        return hora;
    }
    public int getMin(){
        return minuto;
    }
    public int getSeg(){
        return segundo;
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD06_A05;

/**
 *
 * @author ALUMNO
 */
public class Gestor {
    static public String Nombre = "José";
    static public int telefono = 625785845;
    double ImporteDefault = 10000;
    
    public Gestor (String Nombre,int telefono, double ImporteDefault){
        this.Nombre = Nombre;
        this.telefono = telefono;
        this.ImporteDefault = ImporteDefault;
    }
    
    int gettelefono(){
        return telefono;
    }
    
    void datos(){
        System.out.println("nombre: " + Nombre);
        System.out.println("Telefono: " + telefono);
        System.out.println("Importe maximo: " +  ImporteDefault + " euros");
    }
    
    
    
    
   
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio.pkg3;

import java.util.Scanner;

/**
 *
 * @author valex
 */
public class Ejercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here   
        Scanner lector=new Scanner(System.in);
        double sueldo,aumento,nuevoSueldo;
        System.out.println("Ingrese un sueldo");
        sueldo=lector.nextDouble();
        if(sueldo>2000){
            aumento=sueldo*0.20;
            nuevoSueldo=sueldo+aumento;
            System.out.println("El nuevo sueldo es"+nuevoSueldo);
        }else{
            aumento=sueldo*0.10;
            nuevoSueldo=sueldo+aumento;
            System.out.println("El nuevo sueldo es"+nuevoSueldo); 
        }
        
        
    }
    
}

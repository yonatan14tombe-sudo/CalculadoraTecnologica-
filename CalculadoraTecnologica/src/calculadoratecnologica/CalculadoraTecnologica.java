/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoratecnologica;

import java.util.Scanner;

/**
 *
 * @author yonatan
 */
public class CalculadoraTecnologica {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
int l1,l2;
Scanner sc  = new Scanner (System.in);
System.out.print("ingresa un numero");
l1 = sc.nextInt();
System.out.print("ingresa un numero");
l2 = sc.nextInt();

        int suma = l1 + l2;
        int resta = l1 -l2;
       System.out.print("la suma es" +"="+suma);
              System.out.print("la resta es" +"=" +resta);


    }
    
}

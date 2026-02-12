package com.mycompany.calculadora_act4;
import java.util.Scanner;

public class Calculadora_Act4 {

    public static void main (String[]arg){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Introduce un numero: ");
        int numero1=scanner.nextInt();
        
        System.out.println("Introduce el segundo numero: ");
        int numero2=scanner.nextInt();
        
        int ressuma=numero1+numero2;
        int resresta=numero1-numero2;
        int resmult=numero1*numero2;
        int resdiv=numero1/numero2;
        
        System.out.println("Elige una operacion (+, -, *, /)");
        String operacion=scanner.next();
        switch(operacion){
            case"+":
                System.out.println("El resultado de la suma es: "+ressuma);
                break;
            case"-":
                System.out.println("El resultado de la resta es: "+resresta);
                break;
            case"*":
                System.out.println("El resultado de la multiplicacion es: "+resmult);
                break;
            case"/":
                System.out.println("El resultado de la multiplicacion es: "+resdiv);
                break;
            default:
                System.out.println("Operacion no valida");
                
                    
                
                
        }
        
        
        scanner.close();
        
          
        
        
    }
}
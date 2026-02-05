package com.mycompany.calculadora_act4;
import java.util.Scanner;

public class Calculadora_Act4 {

    public static void main (String[]arg){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Introduce un numero: ");
        int numero1=scanner.nextInt();
        
        System.out.println("Introduce el segundo numero: ");
        int numero2=scanner.nextInt();
        
        int resultadosuma=numero1+numero2;
        int resultadoresta=numero1-numero2;
        int resultadomult=numero1*numero2;
        int resultadodiv=numero1/numero2;
        
        System.out.println("Elige una operacion (+, -, *, /)");
        String operacion=scanner.next();
        switch(operacion){
            case"+":
                System.out.println("El resultado de la suma es: "+resultadosuma);
                break;
            case"-":
                System.out.println("El resultado de la resta es: "+resultadoresta);
                break;
            case"*":
                System.out.println("El resultado de la multiplicacion es: "+resultadomult);
                break;
            case"/":
                System.out.println("El resultado de la multiplicacion es: "+resultadodiv);
                break;
            default:
                System.out.println("Operacion no valida");
                
                    
                
                
        }
        
        
        scanner.close();
        
          
        
        
    }
}
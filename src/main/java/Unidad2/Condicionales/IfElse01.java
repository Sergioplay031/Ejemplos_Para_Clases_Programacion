package Unidad2.Condicionales;

import java.util.Scanner;

/**
 *
 * @author diego
 */
public class IfElse01 {
    public static void main(String[] args) {
        Scanner leeTeclado = new Scanner(System.in);
        
        System.out.println("Introduce edad: ");
        int edad = leeTeclado.nextInt();
        
        
        if (edad >= 80) {
            System.out.println("Es mayor de edad");
            System.out.println("No puede conducir");
            System.out.println("Puede comprar alcohol");
            System.out.println("Puede comprar tabaco");
        }
        else if (edad >= 18) {
            System.out.println("Es mayor de edad");
            System.out.println("Puede conducir");
            System.out.println("Puede comprar alcohol");
            System.out.println("Puede comprar tabaco");
        }
        else {
            System.out.println("Es menor de edad");
            System.out.println("No puede conducir");
            System.out.println("No puede comprar alcohol");
            System.out.println("No puede comprar tabaco");            
        }
        
        System.out.println("Chequeo realizado");
        System.out.println("Fin del programa");
        
        leeTeclado.close();
    }
}

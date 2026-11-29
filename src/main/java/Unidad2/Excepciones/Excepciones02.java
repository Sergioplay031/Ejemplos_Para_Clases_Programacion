package Unidad2.Excepciones;

import java.util.Scanner;

/**
 *
 * @author diego
 */
public class Excepciones02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce un número: ");
        try {
            int numero = numeroNoCero(teclado);
        } catch (CeroException e) {
            System.out.println("ERROR! El cero no está admitido.");
            System.out.println("Motivo: " + e.getMessage());
        }
        
        teclado.close();
    }
    
    public static int numeroNoCero(Scanner s) throws CeroException {
        int numero = s.nextInt();
        
        if (numero == 0) {
            throw new CeroException("No se admiten ceros");
        }
        
        return numero;
    }
    
    public static int sumaSoloPositivos(int a, int b) {
        if (a < 0) {
            throw new IllegalArgumentException("El sumando a no puede ser negativo");
        }
        if (b < 0) {
            throw new IllegalArgumentException("El sumando b no puede ser negativo");
        }
        
        return a + b;
    }
}

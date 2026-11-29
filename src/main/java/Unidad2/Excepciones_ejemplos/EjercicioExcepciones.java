package Unidad2.Excepciones_ejemplos;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author diego
 */
public class EjercicioExcepciones {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduzca un número entero:");
        int numero = 0;
        numero = leerNumero(teclado);

        System.out.println("El número es " + numero);

        teclado.close();
    }

    public static int leerNumero(Scanner teclado) {
        int numero = 0;
        boolean numeroCorrecto = false;
        do {
            try {
                numero = teclado.nextInt();
                numeroCorrecto = true;
            } catch (InputMismatchException e) {
                System.out.println("ERROR! Debe introducir un número entero.");
            }
            teclado.nextLine();
        } while (!numeroCorrecto);
        return numero;
    }
}

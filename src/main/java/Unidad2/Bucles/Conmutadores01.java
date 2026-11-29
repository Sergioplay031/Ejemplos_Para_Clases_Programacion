package Unidad2.Bucles;

import java.util.Scanner;

/**
 * Clase que simula un juego en el que el usuario debe adivinar un número
 * aleatorio entre un mínimo y un máximo.
 *
 * Permite practicar el uso de variables booleanas como conmutadores para
 * controlar la finalización de un bucle.
 *
 * @author diego
 */
public class Conmutadores01 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int max = 10;
        int min = 1;
        int numeroSecreto = (int) (Math.random() * (max - min + 1)) + min;
        int numeroTeclado = 0;
        boolean numeroAcertado = false;

        System.out.println("Adivina el número en el que estoy pensando...");
        System.out.println("(está entre " + min + " y " + max + ")");
        System.out.println("n. secreto: " + numeroSecreto);
        do {
            System.out.println("En qué número estás pensando...? ");
            numeroTeclado = teclado.nextInt();

            numeroAcertado = (numeroTeclado == numeroSecreto);
        } while (!numeroAcertado);

        System.out.println("CORRECTO! HAS ADIVINADO EL NÚMERO!");
        teclado.close();
    }
}

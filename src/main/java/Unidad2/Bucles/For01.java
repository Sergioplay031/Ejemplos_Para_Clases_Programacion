package Unidad2.Bucles;

/**
 * Clase que muestra el funcionamiento del bucle for mediante diferentes
 * ejemplos de repetición.
 *
 * Permite practicar el uso de contadores, incrementos, condiciones y el ámbito
 * de las variables.
 *
 * @author diego
 */
public class For01 {

    public static void main(String[] args) {

        System.out.println("FOR para i:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        System.out.println("FOR para j:");
        int j = 0;
        for (j = 1; j <= 10; j++) {
            System.out.println(j);
        }
        System.out.println("j fuera del bucle: " + j);

        System.out.println("FOR de dos en dos: ");
        for (int i = 0; i <= 10; i += 2) {
            System.out.println(i);
        }

        System.out.println("For de 0 a 20 que muestre los pares:");
        for (int i = 0; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}

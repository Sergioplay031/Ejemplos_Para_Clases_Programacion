package Unidad2.Condicionales;

import java.util.Scanner;

/**
 *
 * @author diego
 */
public class Switch01 {

    public static Scanner leerTeclado = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        do {

            System.out.println("***************************************");
            System.out.println("************* CALCULADORA *************");
            System.out.println("***************************************");
            System.out.println("Elija una opción:");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("0. Salir");
            System.out.println("--------------------------");
            System.out.println("Introduzca opción: ");

            opcion = leerTeclado.nextInt();
            double operando1;
            double operando2;
            double resultado;

            switch (opcion) {
                case 1 -> {
                    operando1 = leerOperando("Introduce primer sumando: ");
                    operando2 = leerOperando("Introduce segundo sumando: ");
                    resultado = operando1 + operando2;
                    System.out.println(operando1
                            + " + "
                            + operando2
                            + " = "
                            + resultado);

                }
                case 2 -> {

                }
                case 3 -> {

                }
                case 4 -> {

                }
                case 0 -> {
                    System.out.println("Bye, bye!");
                }
                default -> {
                    System.out.println("ERROR! Opción incorrecta!");
                }
            }
        } while (opcion != 0);

        leerTeclado.close();
    }

    public static double leerOperando(String mensaje) {
        System.out.println(mensaje);
        double operando = leerTeclado.nextDouble();
        return operando;
    }

}

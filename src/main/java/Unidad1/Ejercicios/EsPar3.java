package Unidad1.Ejercicios;

import java.util.Scanner;

/**
 * Programa que solicita al usuario su nombre y un número. Sirve para practicar
 * la entrada de datos por teclado y el uso de funciones con valores de retorno.
 *
 * @author diego
 */
public class EsPar3 {

    public static Scanner leerTeclado = new Scanner(System.in);

    /**
     * Método principal que solicita el nombre y un número al usuario y muestra
     * los datos introducidos.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        System.out.println("Cómo te llamas?");

        String nomb = leerNombre();

        System.out.println("Hola, " + nomb);

        System.out.println("Introduce número: ");
        int num = leerNumero();

        System.out.println("El número es: " + num);

        leerTeclado.close();
    }

    /**
     * Lee un número entero introducido por teclado.
     *
     * @return Numero entero introducido por el usuario.
     */
    public static int leerNumero() {
        int numero = leerTeclado.nextInt();
        return numero;
    }

    /**
     * Lee el nombre introducido por teclado.
     *
     * @return Nombre introducido por el usuario.
     */
    public static String leerNombre() {
        String nombre = leerTeclado.next();
        return nombre;
    }
}

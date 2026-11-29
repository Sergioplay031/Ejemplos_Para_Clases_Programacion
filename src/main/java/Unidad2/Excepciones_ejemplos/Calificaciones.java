/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2.Excepciones_ejemplos;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Clase que permite introducir las calificaciones de un alumno y calcular su
 * nota media utilizando excepciones personalizadas.
 *
 * @author Sergio
 */
public class Calificaciones {

    public static final double NOTA_MINIMA = 0;
    public static final double NOTA_MAXIMA = 10;

    /**
     * Comprueba que una nota se encuentra dentro del rango permitido.
     *
     * @param nota Nota que queremos comprobar.
     * @throws NotaInvalidaException Si la nota no es válida.
     */
    public static void comprobarNota(double nota)
            throws NotaInvalidaException {

        if (nota < NOTA_MINIMA || nota > NOTA_MAXIMA) {
            throw new NotaInvalidaException(
                    "La nota debe estar entre 0 y 10.");
        }
    }

    /**
     * Solicita una nota hasta que el usuario introduce un valor correcto.
     *
     * @param teclado Scanner utilizado para leer datos.
     * @return Nota válida introducida por el usuario.
     */
    public static double leerNota(Scanner teclado) {
        double nota = 0;
        boolean notaValida = false;

        do {
            try {
                System.out.print("Introduce una nota: ");
                nota = teclado.nextDouble();

                comprobarNota(nota);
                notaValida = true;

            } catch (NotaInvalidaException e) {
                System.out.println("ERROR: " + e.getMessage());

            } catch (InputMismatchException e) {
                System.out.println("ERROR: Introduce un número.");
                teclado.nextLine();
            }

        } while (!notaValida);

        return nota;
    }

    /**
     * Calcula la media de tres calificaciones.
     *
     * @param nota1 Primera calificación.
     * @param nota2 Segunda calificación.
     * @param nota3 Tercera calificación.
     * @return Nota media de las tres calificaciones.
     */
    public static double calcularMedia(double nota1,
            double nota2, double nota3) {

        return (nota1 + nota2 + nota3) / 3;
    }

    /**
     * Muestra si el alumno ha aprobado o suspendido.
     *
     * @param media Nota media del alumno.
     */
    public static void mostrarResultado(double media) {
        System.out.println("Nota media: " + media);

        if (media >= 5) {
            System.out.println("APROBADO");
        } else {
            System.out.println("SUSPENSO");
        }
    }

    /**
     * Método principal que solicita las calificaciones y muestra el resultado
     * final del alumno.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== SISTEMA DE CALIFICACIONES ===");

        double nota1 = leerNota(teclado);
        double nota2 = leerNota(teclado);
        double nota3 = leerNota(teclado);


        mostrarResultado(calcularMedia(nota1, nota2, nota3));

        teclado.close();
    }
}

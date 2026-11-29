package Unidad2.Assert;

import java.util.Arrays;

/**
 * Caja blanca, nivel 3: bucle + condición.
 *
 * V(G) = 3, pero los bucles se prueban con 0, 1 y varias iteraciones:
 *   {}            -> -1  (el bucle no se ejecuta)
 *   {-3}          ->  0  (1 iteración, sale por el return)
 *   {4, 7, 1}     -> -1  (varias iteraciones, sin negativo)
 *   {4, 7, -1, -8} -> 2  (varias iteraciones, sale a mitad)
 *
 * Para depurar: cambia "i < v.length" por "i <= v.length".
 * Los casos 1 y 3 lanzan ArrayIndexOutOfBoundsException; los casos 2 y 4 pasan.
 *
 * @author diego
 */
public class CajaBlanca04 {

    public static void main(String[] args) {
        int[][] casos = {{}, {-3}, {4, 7, 1}, {4, 7, -1, -8}};
        for (int[] v : casos) {
            System.out.println(Arrays.toString(v) + " -> " + primerNegativo(v));
        }
    }

    public static int primerNegativo(int[] v) {
        int i = 0;
        while (i < v.length) {    // decisión 1
            if (v[i] < 0) {       // decisión 2
                return i;
            }
            i++;
        }
        return -1;
    }
}

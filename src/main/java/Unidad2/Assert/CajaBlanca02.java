package Unidad2.Assert;

/**
 * Caja blanca, nivel 1: un if-else (2 caminos).
 *
 * V(G) = decisiones + 1 = 2. Casos: n = -5 (camino 1-2-4) y n = 5 (camino 1-3-4).
 *
 * Pregunta extra: ¿y con Integer.MIN_VALUE? Cubrir todos los caminos
 * no garantiza que no haya errores.
 *
 * @author diego
 */
public class CajaBlanca02 {

    public static void main(String[] args) {
        System.out.println("-5 -> " + valorAbsoluto(-5));
        System.out.println("5  -> " + valorAbsoluto(5));
        System.out.println("MIN_VALUE -> " + valorAbsoluto(Integer.MIN_VALUE));
    }

    public static int valorAbsoluto(int n) {
        int resultado;
        if (n < 0) {              // nodo 1
            resultado = -n;       // nodo 2
        } else {
            resultado = n;        // nodo 3
        }
        return resultado;         // nodo 4
    }
}

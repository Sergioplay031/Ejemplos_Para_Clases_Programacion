package Unidad2.Assert;

/**
 * Ejemplo 3: pruebas de caja blanca (8.3.2).
 *
 * Ahora SÍ miramos el código. Precio de una entrada de cine:
 * - precio base: 8 €
 * - menores de 12 o mayores de 64: 50 % de descuento
 * - los miércoles (día del espectador): 2 € menos, salvo si ya tiene descuento
 * - por cada entrada, 0,50 € de gastos de gestión online
 *
 * Diseñad casos para que:
 * 1. Cada condición sea verdadera y falsa al menos una vez
 *    (edad < 12, edad > 64, esMiercoles, !conDescuento).
 * 2. El bucle se ejecute 0 veces, 1 vez y varias veces.
 *
 * @author diego
 */
public class CajaBlanca01 {

    static final double PRECIO_BASE = 8.0;
    static final double GASTOS_GESTION = 0.5;

    public static void main(String[] args) {
        // Casos de prueba: edad, ¿miércoles?, nº entradas, total esperado
        comprobar(30, false, 1, 8.5);   // sin descuento, no miércoles, bucle 1 vez
        comprobar(30, true, 1, 6.5);    // día del espectador
        comprobar(8, false, 1, 4.5);    // menor: edad < 12 verdadera
        comprobar(70, true, 1, 4.5);    // mayor y miércoles: no se acumulan
        comprobar(30, false, 3, 25.5);  // bucle varias veces
        comprobar(30, false, 0, 0.0);   // bucle 0 veces
        comprobar(12, false, 1, 8.5);   // límite: con 12 ya no hay descuento
        comprobar(64, false, 1, 8.5);   // límite: con 64 todavía no
    }

    /**
     * Calcula el importe total de una compra de entradas.
     *
     * @param edad edad del espectador
     * @param esMiercoles true si la sesión es en miércoles
     * @param numEntradas número de entradas
     * @return importe total en euros
     */
    public static double calcularTotal(int edad, boolean esMiercoles, int numEntradas) {
        double precio = PRECIO_BASE;
        boolean conDescuento = false;

        if (edad < 12 || edad > 64) {               // condición múltiple
            precio = precio * 0.5;
            conDescuento = true;
        }
        if (esMiercoles && !conDescuento) {         // condición múltiple
            precio = precio - 2;
        }

        double total = 0;
        for (int i = 0; i < numEntradas; i++) {     // bucle: 0, 1 y varias veces
            total = total + precio + GASTOS_GESTION;
        }
        return total;
    }

    /**
     * Ejecuta un caso de prueba y muestra si el resultado es el esperado.
     */
    public static void comprobar(int edad, boolean esMiercoles, int numEntradas, double esperado) {
        double obtenido = calcularTotal(edad, esMiercoles, numEntradas);
        String resultado = Math.abs(obtenido - esperado) < 0.001 ? "OK" : "FALLO";
        System.out.printf("%-6s edad %2d, miércoles %-5b, %d entradas -> esperado %5.2f obtenido %5.2f%n",
                resultado, edad, esMiercoles, numEntradas, esperado, obtenido);
    }
}

package Unidad2.Assert;

/**
 * Ejemplo 2: pruebas de caja negra (8.3.1).
 *
 * Especificación del método calificar(nota): - nota de 0 a 10 (entera); fuera
 * de ese rango lanza IllegalArgumentException - 0 a 4: "Insuficiente" · 5:
 * "Suficiente" · 6: "Bien" - 7 y 8: "Notable" · 9 y 10: "Sobresaliente"
 *
 * Sin mirar el código de calificar(): 1. Escribid las clases de equivalencia
 * (válidas y no válidas). 2. Añadid los valores límite de cada clase. 3. Añadid
 * esos casos en main() y ejecutad. ¿Hay algún fallo? ¿Lo habríais encontrado
 * probando solo "un 3 y un 7"?
 *
 * Usa los asserts para lanzar las pruebas y, recuerda, ¡el objetivo es que no
 * salten!
 *
 * @author diego
 */
public class CajaNegra01 {

    /**
     * Tests para evaluar el método calificar
     *
     * @param args
     */
    public static void main(String[] args) {
        int nota = 0;
        String resultado = "";
        String valorEsperado = "";

        System.out.println("Tests para clases de equivalencia VÁLIDAS");

        // Un caso por clase válida... ¿basta?
        nota = 3;
        resultado = calificar(nota);
        valorEsperado = "Insuficiente";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 7;
        resultado = calificar(nota);
        valorEsperado = "Notable";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        // IMPORTANTE: Añadid aquí los valores límite: 0, 4, 5, 6, 8, 9, 10...
        // Clases no válidas: deben lanzar la excepción
        System.out.println("Tests para clases de equivalencia NO VÁLIDAS");
        try {
            nota = -1;
            resultado = calificar(nota);
            valorEsperado = null;

            //Nunca debería llegar a a este assert
            assert false : "Nota " + nota + " devuelve " + resultado + ", cuando debería saltar la excepción IllegalArgumentException";
        } catch (IllegalArgumentException e) {
            System.out.println(nota + "  -> Test OK, excepción: " + e.getMessage());
        }

        try {
            nota = 11;
            resultado = calificar(nota);
            valorEsperado = null;

            //Nunca debería llegar a a este assert
            assert false : "Nota " + nota + " devuelve " + resultado + ", cuando debería saltar la excepción IllegalArgumentException";
        } catch (IllegalArgumentException e) {
            System.out.println(nota + "  -> Test OK, excepción: " + e.getMessage());
        }
    }

    /**
     * Devuelve la calificación de una nota entera.
     *
     * @param nota nota de 0 a 10
     * @return calificación en texto
     * @throws IllegalArgumentException si la nota está fuera de 0..10
     */
    public static String calificar(int nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota fuera de rango: " + nota);
        }
        String calificacion;
        if (nota < 5) {
            calificacion = "Insuficiente";
        } else if (nota < 6) {
            calificacion = "Suficiente";
        } else if (nota < 7) {
            calificacion = "Bien";
        } else if (nota < 8) {
            calificacion = "Notable";
        } else {
            calificacion = "Sobresaliente";
        }
        return calificacion;
    }
}

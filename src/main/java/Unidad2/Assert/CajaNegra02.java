package Unidad2.Assert;

/**
 * Caja negra, nivel 1: un solo intervalo.
 *
 * Especificación: devuelve true si la edad permite votar (18 o más). Edades
 * válidas: 0..120. Fuera de ese rango lanza IllegalArgumentException.
 *
 * Clases de equivalencia: [&lt;0] inválida · [0..17] · [18..120] · [&gt;120]
 * inválida Valores límite: -1, 0, 17, 18, 120, 121
 *
 * @author diego
 */
public class CajaNegra02 {

    /**
     * Tests para evaluar el método puedeVotar
     *
     * @param args
     */
    public static void main(String[] args) {
        int edad = 0;
        boolean resultado = false;
        boolean valorEsperado;

        resultado = puedeVotar(edad);
        valorEsperado = false;
        assert resultado == valorEsperado : "No debería poder votar con edad = " + edad;
        System.out.println("Con edad = " + edad + ", ¿se puede votar? -> " + resultado + " -> Test OK");

        edad = 17;
        resultado = puedeVotar(edad);
        valorEsperado = false;
        assert resultado == valorEsperado : "No debería poder votar con edad = " + edad;
        System.out.println("Con edad = " + edad + ", ¿se puede votar? -> " + resultado + " -> Test OK");

        edad = 18;
        resultado = puedeVotar(edad);
        valorEsperado = true;
        assert resultado == valorEsperado : "Debería poder votar con edad = " + edad;
        System.out.println("Con edad = " + edad + ", ¿se puede votar? -> " + resultado + " -> Test OK");

        edad = 120;
        resultado = puedeVotar(edad);
        valorEsperado = true;
        assert resultado == valorEsperado : "Debería poder votar con edad = " + edad;
        System.out.println("Con edad = " + edad + ", ¿se puede votar? -> " + resultado + " -> Test OK");

        try {
            edad = -1;
            puedeVotar(edad);

            //Nunca debería llegar a a este assert
            assert false : "Debería saltar una excepción! Edad = " + edad;
        } catch (IllegalArgumentException e) {
            System.out.println(edad + "  -> Test OK, excepción: " + e.getMessage());
        }

        try {
            edad = 121;
            puedeVotar(121);

            //Nunca debería llegar a a este assert
            assert false : "Debería saltar una excepción! Edad = " + edad;
        } catch (IllegalArgumentException e) {
            System.out.println(edad + "  -> Test OK, excepción: " + e.getMessage());
        }
    }

    /**
     * Evalúa si se puede votar teniendo la edad introducida.
     *
     * @param edad Edad a evaluar.
     * @return true si la edad está en el rango [0, 120]
     */
    public static boolean puedeVotar(int edad) {
        if (edad < 0 || edad > 120) {
            throw new IllegalArgumentException("Edad fuera de rango: " + edad);
        }
        return edad >= 18;
    }
}

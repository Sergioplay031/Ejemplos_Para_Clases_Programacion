package Unidad2.Assert;

/**
 * Caja negra, nivel 2: varios intervalos.
 *
 * Especificación: nota de 0 a 10. [0, 5) Insuficiente · [5, 6) Suficiente · [6,
 * 7) Bien [7, 9) Notable · [9, 10] Sobresaliente · otro valor: Nota no válida
 *
 * Prueba: cambia "nota < 7" por "nota <= 7". Los valores del centro (6.5, 8) no
 * detectan el fallo; solo el valor límite 7 lo hace.
 *
 * @author diego
 */
public class CajaNegra03 {

    /**
     * Tests para evaluar el método calificacion
     *
     * @param args
     */
    public static void main(String[] args) {
        double nota = -0.01;
        String resultado = "";
        String valorEsperado = "";

        nota = -0.01;
        resultado = calificacion(nota);
        valorEsperado = "Nota no válida";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 0;
        resultado = calificacion(nota);
        valorEsperado = "Insuficiente";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 4.99;
        resultado = calificacion(nota);
        valorEsperado = "Insuficiente";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 5;
        resultado = calificacion(nota);
        valorEsperado = "Suficiente";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 5.99;
        resultado = calificacion(nota);
        valorEsperado = "Suficiente";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 6;
        resultado = calificacion(nota);
        valorEsperado = "Bien";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 6.99;
        resultado = calificacion(nota);
        valorEsperado = "Bien";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 7;
        resultado = calificacion(nota);
        valorEsperado = "Notable";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 8.99;
        resultado = calificacion(nota);
        valorEsperado = "Notable";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 9;
        resultado = calificacion(nota);
        valorEsperado = "Sobresaliente";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 10;
        resultado = calificacion(nota);
        valorEsperado = "Sobresaliente";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");

        nota = 10.01;
        resultado = calificacion(nota);
        valorEsperado = "Nota no válida";
        assert resultado.equals(valorEsperado) : "Nota " + nota + " devuelve " + resultado + ", cuando debería ser " + valorEsperado;
        System.out.println(nota + " -> " + resultado + " -> Test OK");
    }

    public static String calificacion(double nota) {
        if (nota < 0 || nota > 10) {
            return "Nota no válida";
        }
        if (nota < 5) {
            return "Insuficiente";
        }
        if (nota < 6) {
            return "Suficiente";
        }
        if (nota < 7) {
            return "Bien";
        }
        if (nota < 9) {
            return "Notable";
        }
        return "Sobresaliente";
    }
}

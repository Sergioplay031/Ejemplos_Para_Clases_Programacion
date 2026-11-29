package Unidad2.Assert;

/**
 * Caja blanca, nivel 2: condiciones compuestas.
 *
 * Cobertura de decisión (el if sale true y false): 2024 y 2023.
 * Cobertura de condición (cada condición simple sale true y false):
 * 2024, 2023, 1900 y 2000.
 *
 * Actividad: desglosa el if en if anidados (esBisiestoAnidado),
 * dibuja el grafo de flujo y calcula V(G) = 4.
 *
 * @author diego
 */
public class CajaBlanca03 {

    public static void main(String[] args) {

        int anio = 2024;
        System.out.println(anio + " -> " + esBisiesto(anio)
                + " / " + esBisiestoAnidado(anio));

        anio = 2023;
        System.out.println(anio + " -> " + esBisiesto(anio)
                + " / " + esBisiestoAnidado(anio));

        anio = 1900;
        System.out.println(anio + " -> " + esBisiesto(anio)
                + " / " + esBisiestoAnidado(anio));

        anio = 2000;
        System.out.println(anio + " -> " + esBisiesto(anio)
                + " / " + esBisiestoAnidado(anio));

//        int[] casos = {2024, 2023, 1900, 2000};
//        for (int anio : casos) {
//            System.out.println(anio + " -> " + esBisiesto(anio)
//                    + " / " + esBisiestoAnidado(anio));
//        }
    }

    public static boolean esBisiesto(int anio) {
        if ((anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0) {
            return true;
        }
        return false;
    }

    // La misma lógica con una condición simple en cada decisión: 3 decisiones, V(G) = 4
    public static boolean esBisiestoAnidado(int anio) {
        if (anio % 400 == 0) {
            return true;
        }
        if (anio % 100 == 0) {
            return false;
        }
        if (anio % 4 == 0) {
            return true;
        }
        return false;
    }
}

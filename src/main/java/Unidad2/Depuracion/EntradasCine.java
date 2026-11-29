package Unidad2.Depuracion;

/**
 * ¿Qué está ocurriendo y por qué? Usa el debugger para averiguarlo.
 * Averiguar por qué el sistema le cobra de más a un cliente que cumple todos
 * los requisitos para una promoción especial de entrada gratuita.
 * @author dgs
 */
public class EntradasCine {
    public static void main(String[] args) {
        int edadCliente = 70;
        boolean esDiaDelEspectador = false;
        double precioEntrada = 10.0;

        // La entrada es gratis (0.0) si es el día del espectador O si es mayor de 65 años.
        // Pero además, hoy hay un recargo fijo de mantenimiento de 2.0 para TODOS excepto gratis.
        // El programador escribió esto:
        if (esDiaDelEspectador || edadCliente > 65) {
            precioEntrada = 0.0;
        } else {
            precioEntrada = precioEntrada + 2.0;
        }

        // Bug: El programador aplicó un impuesto general abajo sin anidar bien
        precioEntrada = precioEntrada + 2.0;

        // Alarma de depuración: Si es mayor de 65, debería pagar 0.0 (o solo el recargo si aplicara, pero el assert exige 0.0)
        assert precioEntrada == 0.0 : "ERROR: A la tercera edad se le cobró: " + precioEntrada;
    }
}

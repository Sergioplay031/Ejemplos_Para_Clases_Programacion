package Unidad2.Depuracion;

/**
 * ¿Qué está ocurriendo y por qué? Usa el debugger para averiguarlo.
 * Este cajero no cuenta correctamente el número de intentos de acceso.
 * 
 * @author dgs
 */
public class CajeroAutomatico {

    public static void main(String[] args) {
        int intentosRestantes = 3;
        boolean pinCorrecto = false;

        // Simulamos que el usuario introduce el PIN mal 3 veces seguidas
        while (intentosRestantes > 0 && !pinCorrecto) {
            System.out.println("PIN incorrecto. Le quedan " + intentosRestantes + " intentos.");

            // Pista para el debugger: inspecciona el valor de la variable en cada vuelta
            intentosRestantes = intentosRestantes--;
        }

        // Alarma de depuración
        assert intentosRestantes == 0 : "ERROR: El bucle terminó pero quedan intentos: " + intentosRestantes;
        System.out.println("Tarjeta bloqueada por seguridad.");
    }
}

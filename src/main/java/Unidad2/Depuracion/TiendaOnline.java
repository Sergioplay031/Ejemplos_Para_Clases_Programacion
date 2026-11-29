package Unidad2.Depuracion;

/**
 * ¿Qué está ocurriendo y por qué? Usa el debugger para averiguarlo.
 * 
 * El código funciona perfectamente en fase de pruebas (con -ea activado),
 * pero cuando se desactiva el assert para producción, el programa deja de
 * aplicar los descuentos VIP.
 *
 * @author dgs
 */
public class TiendaOnline {

    private static boolean esClienteVIP = false;

    public static void main(String[] args) {
        // Simulamos que el sistema detecta que el cliente sí es VIP
        activarEstadoVIP();

        // Alarma de depuración interna
        assert verificarYRegistrarVIP()
                : "ERROR INTERNO: El estado VIP no está activo";

        double precioFinal = calcularPrecio(100.0);
        System.out.println("Precio final para el cliente: " + precioFinal);
    }

    private static void activarEstadoVIP() {
        esClienteVIP = true;
    }

    private static boolean verificarYRegistrarVIP() {
        // Simulamos que guarda en base de datos y devuelve el estado actual
        System.out.println("[Log Interno] Registrando estado VIP...");
        return esClienteVIP;
    }

    private static double calcularPrecio(double base) {
        /*
        Pista para el debugger: ¿Qué valor tiene 'esClienteVIP' aquí en modo
        normal vs producción?
         */
        if (esClienteVIP) {
            return base * 0.8; // 20% descuento
        }
        return base;
    }
}

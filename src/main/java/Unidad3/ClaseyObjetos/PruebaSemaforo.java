package unidad03.semaforo;

/**
 * Apartado 2.5. Mensajes: dos objetos de la misma clase, cada uno con su
 * propio estado, que responden a los mismos mensajes.
 *
 * @author dgs
 */
public class PruebaSemaforo {
    /**
     * Ejecuta el ejemplo desde la consola o inicia su interfaz.
     * @param args Argumentos de la línea de comandos.
     */

    public static void main(String[] args) {
        Semaforo calleMayor = new Semaforo();
        Semaforo plaza = new Semaforo();

        calleMayor.cambiar();
        System.out.println("Calle Mayor: " + calleMayor.getColor()); // verde
        System.out.println("Plaza: " + plaza.getColor());            // rojo

        for (int i = 0; i < 4; i++) {
            plaza.cambiar();
            System.out.println("Plaza: " + plaza.getColor());
        }
    }
}

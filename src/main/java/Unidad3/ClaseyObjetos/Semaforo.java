package unidad03.semaforo;

/**
 * Apartado 2. Las definiciones formales en una clase sencilla:
 * - Clase: Semaforo (el molde).
 * - Atributo: color (el estado de cada objeto). Es privado: encapsulamiento.
 * - Métodos: cambiar() y getColor(). Son públicos: forman su interfaz.
 * - Abstracción: de un semáforo real solo nos interesa su color.
 *
 * @author dgs
 */
public class Semaforo {

    private String color = "rojo";

    /** Pasa al siguiente color: rojo → verde → ámbar → rojo. */
    public void cambiar() {
        if (color.equals("rojo")) {
            color = "verde";
        } else if (color.equals("verde")) {
            color = "ámbar";
        } else {
            color = "rojo";
        }
    }
    /**
     * Obtiene color.
     * @return Resultado de get color.
     */

    public String getColor() {
        return color;
    }
}

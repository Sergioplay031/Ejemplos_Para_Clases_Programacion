package Unidad2.Bucles;

/**
 * Clase que muestra el funcionamiento del bucle while. Permite comprobar cómo
 * se repite un bloque de instrucciones mientras se cumple una condición.
 *
 * @author diego
 */
public class While01 {

    public static void main(String[] args) {
        int contador = 25;

        while (contador <= 5) {
            System.out.println(contador);
            contador++;
        }
        System.out.println("Fin del programa");
    }
}

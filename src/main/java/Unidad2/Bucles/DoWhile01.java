package Unidad2.Bucles;

/**
 * Clase que muestra el funcionamiento del bucle do-while.
 * Permite comprobar cómo se ejecuta un bloque de instrucciones
 * al menos una vez, aunque la condición sea falsa.
 *
 * @author diego
 */
public class DoWhile01 {
    public static void main(String[] args) {
        int contador = 25;
        
        do {
            System.out.println(contador);
            contador++;
        } while(contador <= 5);
        
        System.out.println("Fin del programa");
    }
}

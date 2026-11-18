package EjemploAssertClase;


import java.util.Scanner;


/**
 * 
 * @author Sergio
 */
public class CajeroAssert {
 /**
 * Muestra el menú del cajero y permite seleccionar una opción.
 *
 * @param teclado Scanner utilizado para leer la opción.
 * @return La opción seleccionada por el usuario.
 */
    private static int menuCajero(Scanner teclado) {
        System.out.println("=== CAJERO ===");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Retirar dinero");
        System.out.println("0. Salir");
        int opcion = teclado.nextInt();
        return opcion;
    }
/**
 * Retira una cantidad de dinero del saldo disponible.
 *
 * @param saldo Saldo actual del usuario.
 * @param cantidad Cantidad de dinero que se desea retirar.
 * @return El saldo restante después de realizar la retirada.
 */
    public static double retirar(double saldo,double cantidad) {
        return saldo - cantidad;
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        double saldo = 1000;
        int opcion;

        do {
            opcion = menuCajero(teclado);

            switch (opcion) {
                case 1 -> {
                    System.out.println("Saldo: " + saldo);
                }
                case 2 -> {
                    System.out.println("Dime cuanta cantidad quieres retirar:");
                    double cantidadRetirado = teclado.nextDouble();
                    saldo = retirar(saldo,cantidadRetirado);

                    assert saldo >= 0
                            : "No tienes dinero suficiente";

                    System.out.println("Retirada correcta");
                }
                case 3 -> {
                    System.out.println("Adios");
                }
                default -> {
                    System.out.println("Opcion incorrecta");
                }
            }

        } while (opcion != 0);
    }

}

package Unidad2.Condicionales;

import java.util.Scanner;

/**
 * Operador ternario Queremos aplicar un impuesto a la cesta de la compra, pero
 * dependiendo del producto se aplica uno u otro:
 * <ul>
 * <li>Tipo Reducido (10%): Se aplica a productos que se consideran de primera
 * necesidad relativa o de sectores específicos que se quiere incentivar.</li>
 * <ul>
 * <li>Ejemplos: Alimentos en general (carne, pescado, aceite), agua potable,
 * medicamentos para uso veterinario, gafas y lentillas, y servicios de
 * hostelería o transporte de viajeros.</li>
 * </ul>
 * </ul>
 * <ul>
 * <li>Tipo Superreducido (4%): Reservado para productos de primerísima
 * necesidad.</li>
 * <ul>
 * <li>Ejemplos: Pan, leche, huevos, queso, frutas, verduras, legumbres,
 * libros.</li>
 * </ul>
 * </ul>
 *
 * @author diego
 */
public class OperadorTernario01 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca un producto: ");
        String producto = teclado.next();

        boolean esProductoSuperreducido = esSuperReducido(producto);

        double impuestoAAplicar = (esProductoSuperreducido)
                ? 0.04 // 4%
                : 0.1;  // 10%
        
        String mensaje = (esProductoSuperreducido)
                ? "A este producto se le aplica el impuesto superreducido"
                : "A este producto se le aplica el impuesto reducido";
        
        System.out.println(mensaje + ": " + impuestoAAplicar);

        
        teclado.close();
    }

    /**
     * Comprueba si al producto introducido se le aplica el impuesto
     * superreducido.
     *
     * @param producto
     * @return
     */
    public static boolean esSuperReducido(String producto) {
        boolean productoSuperReducido = false;

        switch (producto.toLowerCase()) {
            case "pan", "leche",
                    "huevos", "queso",
                    "frutas", "fruta",
                    "verduras", "verdura",
                    "legumbres", "libros", "libro" -> {
                productoSuperReducido = true;
            }
            default -> {
                productoSuperReducido = false;
            }
        }
        
        return productoSuperReducido;
    }
}

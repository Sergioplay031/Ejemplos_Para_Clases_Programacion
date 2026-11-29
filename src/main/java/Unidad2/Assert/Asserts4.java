package Unidad2.Assert;

import java.util.Scanner;

/**
 * En esta ocasión Noah nos trae un ejemplo de cómo usar los assert en
 * Precondición (dentro del método calcularPrecioFinal) y Poscondición (después
 * de ejecutar el método).
 *
 * IMPORTANTE: jamás deben usarse los assert para validar datos ni modificar
 * valores. SOLO DEBEN COMPROBAR SI SE CUMPLEN O NO CIERTAS CONDICIONES.
 *
 * @author noahf
 */
public class Asserts4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce el precio del producto: ");
        double precio = teclado.nextDouble();

        System.out.println("Introduce el descuento aplicado: ");
        double descuento = teclado.nextDouble();

        double precioFinal = calcularPrecioFinal(precio, descuento);
        assert precioFinal <= precio : "Deberia tener algun descuento";

        System.out.println("Precio original: " + precio + " euros");
        System.out.println("Descuento: " + descuento + "%");
        System.out.println("Precio final: " + precioFinal + " euros");
    }

    /**
     * Calcula el precio final tras aplicar al precio el descuento (en %).
     *
     * @param precio Precio del producto.
     * @param descuento Descuento a aplicar.
     * @return Precio final tras aplicar el descuento
     */
    public static double calcularPrecioFinal(double precio, double descuento) {
//        Precondición
//        assert precio >= 0 : "El precio no puede ser negativo";
//        assert descuento >= 0 && descuento <= 100 : "El descuento debe estar entre 0 y 100";

        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");

        }

        if (descuento < 0 && descuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100. ");
        }
        return precio - (precio * descuento / 100);
    }
}

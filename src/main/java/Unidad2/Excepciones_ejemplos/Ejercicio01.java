package Unidad2.Excepciones_ejemplos;

import java.util.Scanner;

/**
 * Simular la retirada de efectivo de una cuenta bancaria.
 *
 * @author diego
 */
public class Ejercicio01 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double saldoCuenta = 2987.79;
        double cantidad = 0;

        System.out.println("Saldo inicial de la cuenta: " + saldoCuenta);

        try {
            System.out.println("Indique cuánto quiere retirar: ");
            cantidad = teclado.nextDouble();
            
            saldoCuenta = retirarEfectivo(saldoCuenta, cantidad);
            System.out.println("Se han retirado " + cantidad + "€");
            System.out.println("La cuenta se queda con el saldo: " + saldoCuenta + "€");
        }
        catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
            System.out.println("Va a retirar el total de su cuenta.");
            System.out.println("Se han retirado " + saldoCuenta + "€");
            saldoCuenta = 0;
            System.out.println("La cuenta se queda con el saldo: " + saldoCuenta + "€");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            if (cantidad == 0) {
                System.out.println("Debe indicar alguna cantidad");
            }
            else {
                System.out.println("Debe indicar una cantidad positiva.");
            }
        }
        catch (Exception e) {
            System.out.println("ERROR! Motivo: " + e.getMessage());
        }

        teclado.close();
    }

    /**
     * Resta al saldo de la cuenta el importe a retirar. Si el importe a retirar
     * supera el saldo de la cuenta, debe lanzar una excepción de tipo
     * IllegalArgumentException.
     *
     * @param saldoCuenta Saldo actual de la cuenta
     * @param cantidadARetirar Importe a retirar de la cuenta
     * @return saldo de la cuenta actualizado
     */
    public static double retirarEfectivo(double saldoCuenta, double cantidadARetirar) throws SaldoInsuficienteException {
        if (cantidadARetirar <= 0) {
            throw new IllegalArgumentException("La cantidad a retirar debe ser mayor que 0.");
        }
        if (cantidadARetirar > saldoCuenta) {
            throw new SaldoInsuficienteException("No puede superar la cantidad de " + saldoCuenta + "€");
        }
        double saldoActualizado = saldoCuenta - cantidadARetirar;
        return saldoActualizado;
    }
}

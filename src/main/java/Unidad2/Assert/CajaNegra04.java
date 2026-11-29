package Unidad2.Assert;

/**
 * Caja negra, nivel 3: varias entradas combinadas.
 *
 * Especificación (precio de una entrada de cine): Precio base 8 €. Menores de
 * 12 o mayores de 65: 50 % de descuento. Miércoles (dia == 3): 2 € menos,
 * después del descuento por edad. Edad válida 0..120; día válido 1..7. Si no,
 * devuelve -1.
 *
 * Pregunta: ¿qué debe pasar con edad = 65? «Mayores de 65» es ambiguo: las
 * pruebas también sirven para detectar fallos en la especificación.
 *
 * @author diego
 */
public class CajaNegra04 {

    /**
     * Tests para evaluar el método precioEntrada
     *
     * @param args
     */
    public static void main(String[] args) {
        int edad = 30;  // adulto
        int dia = 1;    // día normal
        double resultado = precioEntrada(edad, dia);
        double valorEsperado = 8.0;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        edad = 30;  // adulto
        dia = 3;    // miércoles
        resultado = precioEntrada(edad, dia);
        valorEsperado = 6.0;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        edad = 8;   // niño
        dia = 5;    // día normal
        resultado = precioEntrada(edad, dia);
        valorEsperado = 4.0;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        edad = 8;   // niño
        dia = 3;    // miércoles
        resultado = precioEntrada(edad, dia);
        valorEsperado = 2.0;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        edad = 70;  // mayor
        dia = 3;    // miércoles
        resultado = precioEntrada(edad, dia);
        valorEsperado = 2.0;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        edad = 11;  // límite niño
        dia = 2;    // límite niño
        resultado = precioEntrada(edad, dia);
        valorEsperado = 4.0;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        edad = 12;  // límite adulto
        dia = 2;    // límite adulto
        resultado = precioEntrada(edad, dia);
        valorEsperado = 8.0;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        edad = 65;  // ¿adulto o mayor?
        dia = 2;    // ...
        resultado = precioEntrada(edad, dia);
        valorEsperado = 8.0;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        edad = 66;  // límite mayor
        dia = 2;    // ...
        resultado = precioEntrada(edad, dia);
        valorEsperado = 4.0;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        // En este caso, debe devolver -1
        edad = -1;  // edad inválida
        dia = 2;    // ...
        resultado = precioEntrada(edad, dia);
        valorEsperado = -1;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        // En este caso, debe devolver -1
        edad = 30;  // 
        dia = 0;    // día inválido
        resultado = precioEntrada(edad, dia);
        valorEsperado = -1;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");

        // En este caso, debe devolver -1
        edad = 30;  // 
        dia = 8;    // día inválido
        resultado = precioEntrada(edad, dia);
        valorEsperado = -1;
        assert resultado == valorEsperado : "Edad=" + edad + ", dia=" + dia + " -> " + resultado + ", pero debería devolver " + valorEsperado;
        System.out.println("Edad=" + edad + ", dia=" + dia + " -> " + resultado + " -> Test OK");
    }

    public static double precioEntrada(int edad, int dia) {
        if (edad < 0 || edad > 120 || dia < 1 || dia > 7) {
            return -1;
        }
        double precio = 8;
        if (edad < 12 || edad > 65) {
            precio *= 0.5;
        }
        if (dia == 3) {
            precio -= 2;
        }
        return precio;
    }
}

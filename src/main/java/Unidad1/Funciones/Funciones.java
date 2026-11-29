package Unidad1.Funciones;

/**
 * Clase que muestra el funcionamiento de los métodos en Java. Permite practicar
 * el uso de parámetros, variables y valores de retorno.
 */
public class Funciones {

    /**
     * Variable estática accesible desde los métodos de la clase.
     */
    public static int numeroDeLaBestia = 666;

    /**
     * Método principal que ejecuta los diferentes ejemplos de funciones.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        int numero = 12;

        saludar();
        saludar2("Diego");

        String nombreAlumno = "Anselmo";
        saludar2(nombreAlumno);

        saludar3("Federica", "López Sánchez");

        double suma = sumar(3, 5);
        System.out.println("5 + 3 = " + suma);

        System.out.println("Otra suma = " + sumar(numero, numero));

        System.out.println(sumar2(3, 4, 5, 6));

        System.out.println(8 / (2 * 4));
    }

    /**
     * Muestra un saludo general junto al valor de la variable estática
     * numeroDeLaBestia.
     */
    public static void saludar() {
        System.out.println("Hola a todo el mundo!! " + numeroDeLaBestia);
    }

    /**
     * Muestra un saludo personalizado.
     *
     * @param nombre Nombre de la persona que queremos saludar.
     */
    public static void saludar2(String nombre) {
        System.out.println("Hola, " + nombre);
    }

    /**
     * Muestra un saludo utilizando el nombre y los apellidos.
     *
     * @param nombre Nombre de la persona.
     * @param apellidos Apellidos de la persona.
     */
    public static void saludar3(String nombre, String apellidos) {
        System.out.println("Hola, " + nombre + " " + apellidos);
    }

    /**
     * Realiza la suma de dos números enteros.
     *
     * @param a Primer número.
     * @param b Segundo número.
     * @return Resultado de la suma como tipo double.
     */
    public static double sumar(int a, int b) {
        int suma = a + b;
        return suma;
    }

    /**
     * Realiza la suma de cuatro números enteros.
     *
     * @param a Primer número.
     * @param b Segundo número.
     * @param c Tercer número.
     * @param d Cuarto número.
     * @return Resultado de la suma como tipo int.
     */
    public static int sumar2(int a, int b, int c, int d) {
        int suma = a + b + c + d;
        return suma;
    }
}

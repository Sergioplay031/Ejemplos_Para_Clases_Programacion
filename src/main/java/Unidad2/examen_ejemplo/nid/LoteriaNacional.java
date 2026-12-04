package Unidad2.examen_ejemplo.nid;

import java.util.Scanner;
import java.util.InputMismatchException;
import static java.lang.Math.random;
import static java.lang.Math.pow;

/**
 * Una administración de lotería nos pide un programa que simule un sorteo. El
 * bombo contiene 100.000 bolas, numeradas del 00000 al 99999, y en un mismo
 * sorteo no puede salir dos o más veces el mismo número.
 *
 * @author noahf
 */
public class LoteriaNacional {

    /**
     * Valores min y max de las bolas. Define constantes para estos valores
     * mínimo y máximo: BOLA_MIN (0), BOLA_MAX (99999).
     */
    public static final int BOLA_MIN = 0;
    public static final int BOLA_MAX = 99999;

    /**
     * Posibilidad de anulacion de billete. 1. Por robo: Si un billete ha sido
     * robado antes de salir a la venta o en un punto de venta oficial. 2. Por
     * defectos: Un billete puede ser anulado por fallos graves en el
     * etiquetado, duplicidades o defectos de fabricación detectados antes de su
     * distribución. 3. Por destrucción por catástrofe: Si un billete ha sido
     * destruido antes de su venta por incendios, inundaciones u otros
     * siniestros que hacen imposible recuperarlo, el billete queda anulado.
     */
    public static final int BILLETE_NULO_POR_ROBO = -1;
    public static final int BILLETE_NULO_POR_DEFECTOS = -1;
    public static final int BILLETE_NULO_POR_CATASTROFE = -1;
    /**
     * Cuantia exacta de los premios mayores.
     */
    public static final int PRIMER_PREMIO = 60000;
    public static final int SEGUNDO_PREMIO = 30000;
    public static final int TERCER_PREMIO = 10000;
    /**
     * Cuantia exacta de los premios menores.
     */
    public static final int CIFRAS4_PREMIO = 1000;
    public static final int CIFRAS3_PREMIO = 500;
    public static final int CIFRAS2_PREMIO = 100;
    public static final int CIFRAS1_PREMIO = 50;

    /**
     * Sigue una line de accion de diferentes metodos para conseguir el
     * resultado que queremos. En el defino un objeto Scanner para poder
     * introducir un numero por teclado en el metodo
     * getCompra(numElegido,leerTeclado) definiendo num elegido.
     *
     * @param args
     */
    public static void main(String[] args) {
        Scanner leerTeclado = new Scanner(System.in);
        int numElegido = 0;

        System.out.println("""
                           
                           ----------Loteria Nacional--------
                           
                           """);
        numElegido = getCompra(numElegido, leerTeclado);
        System.out.println("""
                           
                           ----------PREMIOS MAYORES--------
                           
                           """);
        premioMayor(numElegido);
        System.out.println("""
                           
                           ----------PREMIOS MENORES--------
                           
                           """);
        premioMenor(numElegido);

        leerTeclado.close();
    }

    /**
     * Solo si no le ha tocado un premio mayor, sorteará cuatro terminaciones
     * independientes y las mostrará con sus premios El programa debe generar un
     * número aleatorio para cada uno de esos premios de terminación, en los
     * rangos indicados. Estos numeros se guardan sucesivamente para despues
     * introducirlos en el metodo printPremioMenor();
     *
     * @param numElegido
     * @throws AssertionError
     */
    public static void premioMenor(int numElegido) throws AssertionError {
        int numeroPremiado;
        int termElegida1 = 0;
        int termElegida2 = 0;
        int termElegida3 = 0;
        int termElegida4 = 0;
        int termUnaCif = 0;
        int termDosCif = 0;
        int termTresCif = 0;
        int termCuatroCif = 0;
        for (int j = 4; j >= 1; j--) {
            numeroPremiado = getNumero();
            int terminacionPremio = extraerTerminacion(numeroPremiado, j);
            int terminacionElegido = extraerTerminacion(numElegido, j);
            switch (j) {

                case 1 -> {
                    termUnaCif = terminacionPremio;
                    System.out.println("Premio de " + CIFRAS1_PREMIO + " € para las " + j + " últimas cifras:" + terminacionPremio);
                    termElegida1 = terminacionElegido;
                }
                case 2 -> {
                    termDosCif = terminacionPremio;
                    System.out.println("Premio de " + CIFRAS2_PREMIO + " € para las " + j + " últimas cifras:" + terminacionPremio);
                    termElegida2 = terminacionElegido;

                }
                case 3 -> {
                    termTresCif = terminacionPremio;
                    System.out.println("Premio de " + CIFRAS3_PREMIO + " € para las " + j + " últimas cifras:" + terminacionPremio);
                    termElegida3 = terminacionElegido;
                }
                case 4 -> {
                    termCuatroCif = terminacionPremio;
                    System.out.println("Premio de " + CIFRAS4_PREMIO + " € para las " + j + " últimas cifras:" + terminacionPremio);
                    termElegida4 = terminacionElegido;
                }
                default ->
                    throw new AssertionError();
            }

        }
        
        System.out.println(" ");
        printPremioMenor(termElegida1, termUnaCif, termElegida2, termDosCif, termElegida3, termTresCif, termElegida4, termCuatroCif);
    }

    /**
     * Este metodo es un bucle que sirve para que si el numero elegido se
     * encuentra en un valor invalido, repetir la pregunta interceptando el
     * error.
     *
     * @param numElegido
     * @param leerTeclado
     * @return numeroElegido validado.
     */
    public static int getCompra(int numElegido, Scanner leerTeclado) {
        boolean valido = false;
        do {
            try {
                System.out.println("¿Qué número de lotería desea comprar?");
                numElegido = leerTeclado.nextInt();

                valido = esNumeroValido(numElegido);

            } catch (InputMismatchException e) {
                System.out.println("ERROR! Se ha introducido "
                        + "un valor que no es entero " + e.getMessage());
                leerTeclado.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR!" + e.getMessage());
            } catch (BilleteNuloException e) {
                System.out.println("ERROR!" + e.getMessage());
            } catch (Exception e) {
                System.out.println("ERROR!" + e.getMessage());
            }

        } while (!valido);
        System.out.printf("Ha comprado usted el número %d \n"
                + "Procedamos al sorteo.\n", numElegido);
        return numElegido;
    }

    /**
     * Imprime y guarda los diferentes premios mayores que hay, usando despues
     * el metodo printPremioMayor();
     *
     * @param numElegido
     * @throws AssertionError
     */
    public static void premioMayor(int numElegido) throws AssertionError {
        int numeroPremiado = 0;
        int primerPremio = 0;
        int segundoPremio = 0;
        numeroPremiado = getNumero();
        for (int i = 1; i <= 3; i++) {

            switch (i) {

                case 1 -> {
                    System.out.println("El 1.er premio corresponde al número "
                            + numeroPremiado + " con " + PRIMER_PREMIO + " € al décimo");
                    primerPremio = numeroPremiado;
                }
                case 2 -> {
                    numeroPremiado = getNumero(primerPremio);
                    System.out.println("El 2.º premio corresponde al número "
                            + numeroPremiado + " con " + SEGUNDO_PREMIO + " € al décimo");
                    segundoPremio = numeroPremiado;

                }
                case 3 -> {
                    numeroPremiado = getNumero(primerPremio, segundoPremio);
                    System.out.println("El 3.º premio corresponde al número "
                            + numeroPremiado + " con " + TERCER_PREMIO + " € al décimo");

                }
                default ->
                    throw new AssertionError();
            }

        }
        System.out.println(" ");
        printPremioMayor(numElegido, primerPremio, segundoPremio, numeroPremiado);
    }

    /**
     * Comprueba tras haber imprimido todos los premios menores si has alcanzado
     * a conseguir alguno, y para en el mayor de los casos. si no conseguiste
     * ninguno te devuelve un mensaje de "consuelo"
     *
     * @param termElegida1
     * @param termUnaCif
     * @param termElegida2
     * @param termDosCif
     * @param termElegida3
     * @param termTresCif
     * @param termElegida4
     * @param termCuatroCif
     */
    public static void printPremioMenor(int termElegida1, int termUnaCif, int termElegida2, int termDosCif, int termElegida3, int termTresCif, int termElegida4, int termCuatroCif) {
        if (termElegida1 == termUnaCif) {
            System.out.println("¡ENHORABUENA! La última cifra coincide. Ha ganado 50 €");
        } else if (termElegida2 == termDosCif) {
            System.out.println("¡ENHORABUENA! Las 2 últimas cifras coinciden. Ha ganado 100 €");
        } else if (termElegida3 == termTresCif) {
            System.out.println("¡ENHORABUENA! Las 3 últimas cifras coinciden. Ha ganado 500 €");
        } else if (termElegida4 == termCuatroCif) {
            System.out.println("¡ENHORABUENA! Las 4 últimas cifras coinciden. Ha ganado 1000 €");
        } else {
            System.out.println("¡Lo sentimos muchísimo! No ha habido suerte hoy.\n"
                    + "Pero siga jugando. Cualquier día puede tocar...");
        }
    }

    /**
     * Comprueba tras haber imprimido todos los premios mayores si has alcanzado
     * a conseguir alguno. Si no conseguiste ninguno te devuelve un mensaje de
     * "consuelo"
     *
     * @param numElegido
     * @param primerPremio
     * @param segundoPremio
     * @param numeroPremiado
     */
    public static void printPremioMayor(int numElegido, int primerPremio, int segundoPremio, int numeroPremiado) {
        if (numElegido == primerPremio) {
            System.out.println("¡ENHORABUENA! ¡Le ha tocado el 1.º premio!");
        } else if (numElegido == segundoPremio) {
            System.out.println("¡ENHORABUENA! ¡Le ha tocado el 2.º premio!");
        } else if (numElegido == numeroPremiado) {
            System.out.println("¡ENHORABUENA! ¡Le ha tocado el 3.º premio!");
        } else {
            System.out.println("Lo sentimos. No ha habido suerte.\n"
                    + "¡Pero aún puede optar a los premios menores!");
        }
    }

    /**
     * Comprueba si el numero introducido por teclado es valido. lanza
     * diferentes excepciones n cada caso por el que no es valido.
     *
     * @param numero
     * @return
     * @throws BilleteNuloException
     */
    public static boolean esNumeroValido(int numero) throws BilleteNuloException {
        if (numero < BOLA_MIN || numero > BOLA_MAX) {
            throw new IllegalArgumentException("Debe introducir un número entero (0 - 99999)");
        }
        if (numero == BILLETE_NULO_POR_ROBO) {
            throw new BilleteNuloException("Billete anulado. Fue robado "
                    + "antes de sacarlo a la venta.");
        }
        if (numero == BILLETE_NULO_POR_DEFECTOS) {
            throw new BilleteNuloException("Billete anulado. Se detectaron defectos "
                    + "de fabricación antes de su distribución");
        }
        if (numero == BILLETE_NULO_POR_CATASTROFE) {
            throw new BilleteNuloException(" Billete anulado. Se destruyó en un "
                    + "accidente antes de su venta.");
        }

        return true;
    }

    /**
     * Sirve para calcular los premios menores y calcular su comparacion con tu
     * numero.
     *
     * @param delNumero
     * @param paraLosUltimos
     * @return las ultimas "x" cifras de un numero
     */
    public static int extraerTerminacion(int delNumero, int paraLosUltimos) {
        int terminacion;
        double difTerminacion = delNumero % pow(10, paraLosUltimos);

        terminacion = (int) difTerminacion;
        return terminacion;
    }

    /**
     * @return numero aleatorio entre BOLA_MIN y BOLA_MAX.
     */
    public static int aleatorio() {
        return (int) (random() * (BOLA_MAX - BOLA_MIN + 1)) - BOLA_MIN;

    }

    /**
     * Hace un bucle en el que comprueba que el valor generado no sea uno nulo.
     *
     * @return 1er premio
     */
    public static int getNumero() {
        int numAleatorio;
        boolean noNulo = false;
        do {
            numAleatorio = aleatorio();
            if (numAleatorio == BILLETE_NULO_POR_ROBO) {
                noNulo = false;
            }
            if (numAleatorio == BILLETE_NULO_POR_DEFECTOS) {
                noNulo = false;
            }
            if (numAleatorio == BILLETE_NULO_POR_CATASTROFE) {
                noNulo = false;
            }
            noNulo = true;
        } while (!noNulo);

        return numAleatorio;
    }

    /**
     * Hace un bucle en el que comprueba que el valor generado no sea uno nulo
     * ni igual a el primer premio mayor.
     *
     * @return 2do premio
     */
    public static int getNumero(int primerPremio) {
        int numAleatorio = aleatorio();
        boolean noNulo = false;
        do {
            numAleatorio = aleatorio();
            if (numAleatorio == BILLETE_NULO_POR_ROBO) {
                noNulo = false;
            }
            if (numAleatorio == BILLETE_NULO_POR_DEFECTOS) {
                noNulo = false;
            }
            if (numAleatorio == BILLETE_NULO_POR_CATASTROFE) {
                noNulo = false;
            }
            if (numAleatorio == primerPremio) {
                noNulo = false;
            }
            noNulo = true;
        } while (!noNulo);

        return numAleatorio;
    }

    /**
     * Hace un bucle en el que comprueba que el valor generado no sea uno nulo
     * ni igual a el primer premio mayor ni el segundo.
     *
     * @return 3er premio
     */
    public static int getNumero(int primerPremio, int segundoPremio) {
        int numAleatorio = aleatorio();
        boolean noNulo = false;
        do {
            numAleatorio = aleatorio();
            if (numAleatorio == BILLETE_NULO_POR_ROBO) {
                noNulo = false;
            }
            if (numAleatorio == BILLETE_NULO_POR_DEFECTOS) {
                noNulo = false;
            }
            if (numAleatorio == BILLETE_NULO_POR_CATASTROFE) {
                noNulo = false;
            }
            if (numAleatorio == primerPremio) {
                noNulo = false;
            }
            if (numAleatorio == segundoPremio) {
                noNulo = false;
            }

            noNulo = true;
        } while (!noNulo);

        return numAleatorio;
    }

}

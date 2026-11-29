/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad3.ClaseyObjetos;

/**
 * Clase que representa una pistola mediante una simulación. Permite practicar
 * la creación de objetos, constructores, atributos, constantes y métodos.
 *
 * @author Sergio
 */
public class Pistola {

    private static int contadorPistolas = 0;

    private static final int PESO_MINIMO = 500;
    private static final int PESO_MAX = 3000;
    private static final int CARGADOR_MINIMO = 6;
    private static final int CARGADOR_MAXIMO = 100;

    public static final double CALIBRE_9_MM = 9;
    public static final double CALIBRE_10_MM = 10;
    public static final double CALIBRE_11_5_MM = 11.5;

    private int cargador; //capacidad
    private int numBalas;
    private int peso; //gramos
    private double calibre; //diametro del cañon

    /**
     * Constructor que inicializa todos los atributos e incrementa el contador
     * de objetos creados.
     *
     * @param cargador Capacidad del cargador.
     * @param peso Peso en gramos.
     * @param calibre Calibre en milímetros.
     */
    public Pistola(int cargador, int peso, double calibre) {
        setCargador(cargador);
        setPeso(peso);

        setCalibre(calibre);
        contadorPistolas++;
    }

    /**
     * Constructor que utiliza el peso mínimo por defecto.
     *
     * @param cargador Capacidad del cargador.
     * @param calibre Calibre en milímetros.
     */
    public Pistola(int cargador, double calibre) {
        this(cargador, PESO_MINIMO, calibre);
    }

    /**
     * Constructor sin parámetros que inicializa el objeto utilizando los
     * valores predeterminados.
     */
    public Pistola() {
        this(CARGADOR_MINIMO, CALIBRE_9_MM);
    }

    /**
     * El calibre se establece al crear la pistola y ya no se cambia porque
     * habria que cambiar otras partes de ella como el cañon
     *
     * @param calibre
     */
    private void setCalibre(double calibre) {
        if (calibre != CALIBRE_9_MM && calibre != CALIBRE_10_MM
                && calibre != CALIBRE_11_5_MM) {
            calibre = CALIBRE_9_MM;
        }
        this.calibre = calibre;
    }

    /**
     * Establece la capacidad del cargador comprobando que se encuentra dentro
     * de los límites permitidos.
     *
     * @param cargador Nueva capacidad del cargador.
     */
    public void setCargador(int cargador) {
        if (cargador < CARGADOR_MINIMO) {
            this.cargador = CARGADOR_MINIMO;
        } else if (cargador > CARGADOR_MAXIMO) {
            this.cargador = CARGADOR_MAXIMO;
        } else {
            this.cargador = cargador;
        }
        numBalas = this.cargador;
    }

    /**
     * Establece el peso comprobando que se encuentra dentro de los límites
     * permitidos.
     *
     * @param peso Nuevo peso en gramos.
     */
    public void setPeso(int peso) {
        if (peso < PESO_MINIMO) {
            this.peso = PESO_MINIMO;
        } else if (peso > PESO_MAX) {
            this.peso = PESO_MAX;
        } else {
            this.peso = peso;
        }
    }

    /**
     * Devuelve el número total de objetos creados.
     *
     * @return Número de pistolas creadas.
     */
    public int getContadorPistola() {
        return contadorPistolas;
    }

    /**
     * Simula un disparo modificando el estado del objeto.
     */
    public void disparar() {
        if (numBalas == 0) {
            System.out.println("Click");
            return;
        }
        numBalas--;
        System.out.println("Bang!");
    }

    /**
     * Ejecuta repetidamente el método disparar.
     *
     * @param numDisparos Número de repeticiones.
     */
    public void dispararAutomatico(int numDisparos) {
        for (int i = 0; i < numDisparos; i++) {
            disparar();
        }
    }

    /**
     * Restablece el contador de balas si está vacío y ejecuta el método
     * dispararAutomatico.
     */
    public void recargar() {
        if (numBalas == 0) {
            numBalas = cargador;
            System.out.println("Recargando!");
        }
        dispararAutomatico(numBalas);
    }

    /**
     * Devuelve una cadena con la información del objeto.
     *
     * @return Información de los atributos de la pistola.
     */
    @Override
    public String toString() {
        return "\n-----Datos del Arma-----"
                + "\nCargador: " + cargador
                + "\nNum.Balas: " + numBalas
                + "\nPeso: " + peso
                + "\nCalibre: " + calibre
                + "\n-------------------------";
    }

}

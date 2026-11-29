/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2.Excepciones_ejemplos;

/**
 * Excepción personalizada que se produce cuando una nota no se encuentra entre
 * 0 y 10.
 *
 * @author Sergio
 */
public class NotaInvalidaException extends Exception {

    public NotaInvalidaException(String mensaje) {
        super(mensaje);
    }
}

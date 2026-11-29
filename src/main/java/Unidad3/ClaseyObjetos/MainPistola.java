/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad3.ClaseyObjetos;

/**
 *
 * @author Sergio
 */
public class MainPistola {
    public static void main(String[] args) {
        Pistola pistola1 = new Pistola(-10, 1500,50);
        System.out.println(pistola1);
        pistola1.dispararAutomatico(9);
        pistola1.recargar();
        
    }
    
    
}

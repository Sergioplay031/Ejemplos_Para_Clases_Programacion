/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Unidad2.examen_ejemplo.nid;

/**
 *La aplicación debe tener en cuenta la posibilidad de que algunos billetes
 * sean nulos por tres razones distintas: 
 * 
 * 1. Por robo: Si un billete ha sido
 * robado antes de salir a la venta o en un punto de venta oficial. 
 * 
 * 2. Por
 * defectos: Un billete puede ser anulado por fallos graves en el etiquetado,
 * duplicidades o defectos de fabricación detectados antes de su distribución.
 * 
 * 3. Por destrucción por catástrofe: Si un billete ha sido destruido antes de
 * su venta por incendios, inundaciones u otros siniestros que hacen imposible
 * recuperarlo, el billete queda anulado.
 * @author noahf
 */
public class BilleteNuloException extends Exception {

    public BilleteNuloException(String mensaje) {
        super(mensaje);
    }
}

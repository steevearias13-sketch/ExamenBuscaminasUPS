/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.excepciones;

/**
 *
 * @author Steeve
 */

//Excepción personalizada que se lanza cuando el jugador intenta descubrir una casilla que ya se encuentra revelada en el tablero
public class CasillaYaDescubiertaException extends Exception {

    public CasillaYaDescubiertaException(String mensaje) {
        super(mensaje);
    }
}
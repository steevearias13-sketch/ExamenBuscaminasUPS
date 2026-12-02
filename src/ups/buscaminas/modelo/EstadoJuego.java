/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.modelo;

import java.io.Serializable;

/**
 *
 * @author Steeve
 */
// Encapsulamos el estado completo de una partida (tablero y jugador) para serializarlo de forma atómica en un archivo binario
public class EstadoJuego implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Tablero tablero;
    private final Jugador jugador;

    public EstadoJuego(Tablero tablero, Jugador jugador) {
        this.tablero = tablero;
        this.jugador = jugador;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public Jugador getJugador() {
        return jugador;
    }
}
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
/*
 * Clase abstracta que nos representa una celda genérica del tablero de Buscaminas.
 * Implemento Serializable para permitir el guardado binario de la partida.
 */
public abstract class Casilla implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int fila;
    private final int columna;
    private boolean descubierta;
    private boolean marcada;

    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.descubierta = false;
        this.marcada = false;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public boolean isMarcada() {
        return marcada;
    }

    // Marca la casilla como descubierta y elimina cualquier bandera previa.
    public void descubrir() {
        this.descubierta = true;
        this.marcada = false;
    }

    // Coloca o retira una bandera de sospecha si la casilla sigue cubierta.
    public void alternarMarca() {
        if (!this.descubierta) {
            this.marcada = !this.marcada;
        }
    }

    /**
     * Determina el carácter a imprimir en consola según el estado de la casilla.
     * Aplica polimorfismo delegando el símbolo descubierto a las subclases.
     */
    public char obtenerSimboloConsola() {
        if (!descubierta) {
            return marcada ? 'F' : '-';
        }
        return obtenerSimboloDescubierto();
    }

    public abstract boolean esMina();

    protected abstract char obtenerSimboloDescubierto();
}
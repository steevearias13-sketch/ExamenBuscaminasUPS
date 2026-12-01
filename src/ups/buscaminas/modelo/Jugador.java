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

// Representa al jugador de la partida actual, encapsulando su nombre y el conteo de acciones realizadas
public class Jugador implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private int movimientos;

    public Jugador(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Jugador 1";
        } else {
            this.nombre = nombre.trim();
        }
        this.movimientos = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getMovimientos() {
        return movimientos;
    }

    public void incrementarMovimientos() {
        this.movimientos++;
    }
}
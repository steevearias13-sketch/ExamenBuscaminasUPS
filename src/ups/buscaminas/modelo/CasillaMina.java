/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.modelo;

/**
 *
 * @author Steeve
 */
// Representa una casilla que contiene una mina.
public class CasillaMina extends Casilla {
    private static final long serialVersionUID = 1L;

    public CasillaMina(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public boolean esMina() {
        return true;
    }

    @Override
    protected char obtenerSimboloDescubierto() {
        return 'X';
    }
}
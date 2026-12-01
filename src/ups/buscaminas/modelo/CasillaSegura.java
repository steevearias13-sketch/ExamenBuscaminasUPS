/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.modelo;

/**
 *
 * @author Steeve
 */
// Representa una casilla libre de minas que contabiliza cuántas minas existen en sus hasta 8 casillas adyacentes
public class CasillaSegura extends Casilla {
    private static final long serialVersionUID = 1L;
    private int minasAlrededor;

    public CasillaSegura(int fila, int columna) {
        super(fila, columna);
        this.minasAlrededor = 0;
    }

    public int getMinasAlrededor() {
        return minasAlrededor;
    }

    public void setMinasAlrededor(int minasAlrededor) {
        if (minasAlrededor < 0 || minasAlrededor > 8) {
            throw new IllegalArgumentException("El número de minas vecinas debe estar entre 0 y 8.");
        }
        this.minasAlrededor = minasAlrededor;
    }

    @Override
    public boolean esMina() {
        return false;
    }

    @Override
    protected char obtenerSimboloDescubierto() {
        if (minasAlrededor == 0) {
            return 'V';
        }
        return (char) ('0' + minasAlrededor);
    }
}

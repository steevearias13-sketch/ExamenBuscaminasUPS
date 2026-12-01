/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package ups.buscaminas.modelo;

import org.junit.Test;
import static org.junit.Assert.*;
import ups.buscaminas.excepciones.CasillaYaDescubiertaException;

/**
 *
 * @author Steeve
 */
public class TableroTest {

    @Test
    public void testInicializacionAleatoriaCon10Minas() {
        Tablero tablero = new Tablero();
        int conteoMinas = 0;

        for (int f = 0; f < Tablero.FILAS; f++) {
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                if (tablero.getCasilla(f, c).esMina()) {
                    conteoMinas++;
                }
            }
        }
        assertEquals("El tablero estándar debe tener exactamente 10 minas", 10, conteoMinas);
    }

    @Test
    public void testConteoDeMinasAdyacentesIncluyendoDiagonales() {
        boolean[][] mapa = new boolean[10][10];
        // Rodeamos la casilla (2,2) con 3 minas (ortogonal y diagonal)
        mapa[1][1] = true;
        mapa[1][2] = true;
        mapa[2][3] = true;

        Tablero tablero = new Tablero(mapa);
        CasillaSegura centro = (CasillaSegura) tablero.getCasilla(2, 2);

        assertEquals("La casilla (2,2) debe detectar 3 minas vecinas", 3, centro.getMinasAlrededor());
    }

    @Test
    public void testReveladoEnCascadaSeDetieneEnNumeros() throws CasillaYaDescubiertaException {
        boolean[][] mapa = new boolean[10][10];
        // Colocamos una sola mina en (0, 2)
        mapa[0][2] = true;
        Tablero tablero = new Tablero(mapa);

        // Al descubrir (0, 0), debe abrir (0,0) como 'V' y detenerse en (0,1) con '1'
        tablero.descubrirCasilla(0, 0);

        assertTrue(tablero.getCasilla(0, 0).isDescubierta());
        assertEquals('V', tablero.getCasilla(0, 0).obtenerSimboloConsola());

        assertTrue(tablero.getCasilla(0, 1).isDescubierta());
        assertEquals('1', tablero.getCasilla(0, 1).obtenerSimboloConsola());

        assertFalse("La mina en (0,2) no debe descubrirse en cascada", tablero.getCasilla(0, 2).isDescubierta());
    }

    @Test
    public void testDerrotaAlDescubrirMina() throws CasillaYaDescubiertaException {
        boolean[][] mapa = new boolean[10][10];
        mapa[5][5] = true;
        Tablero tablero = new Tablero(mapa);

        tablero.descubrirCasilla(5, 5);

        assertTrue("El juego debe terminar al pisar una mina", tablero.isJuegoTerminado());
        assertFalse("No debe marcarse como victoria", tablero.isVictoria());
        assertEquals('X', tablero.getCasilla(5, 5).obtenerSimboloConsola());
    }

    @Test
    public void testVictoriaAlDescubrirTodasLasCasillasSeguras() throws CasillaYaDescubiertaException {
        boolean[][] mapa = new boolean[10][10];
        mapa[9][9] = true; // 1 mina -> 99 casillas seguras
        Tablero tablero = new Tablero(mapa);

        // Descubrir (0,0) expandirá casi todo el tablero excepto (9,9)
        tablero.descubrirCasilla(0, 0);

        assertTrue("El juego debe terminar en victoria al limpiar las 99 casillas seguras", tablero.isJuegoTerminado());
        assertTrue(tablero.isVictoria());
    }

    @Test(expected = CasillaYaDescubiertaException.class)
    public void testLanzaExcepcionSiCasillaYaEstaDescubierta() throws CasillaYaDescubiertaException {
        boolean[][] mapa = new boolean[10][10];
        mapa[9][9] = true;
        Tablero tablero = new Tablero(mapa);

        tablero.descubrirCasilla(8, 8); // Casilla con '1'
        tablero.descubrirCasilla(8, 8); // Segundo intento debe lanzar la excepción
    }

    @Test(expected = ArrayIndexOutOfBoundsException.class)
    public void testLanzaExcepcionSiCoordenadaEstaFueraDeRango() throws CasillaYaDescubiertaException {
        Tablero tablero = new Tablero();
        tablero.descubrirCasilla(10, 0); // Fila 10 no existe (índices 0..9)
    }
}
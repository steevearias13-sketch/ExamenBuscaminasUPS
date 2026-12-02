/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package ups.buscaminas.persistencia;

import java.io.File;
import java.io.IOException;
import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;
import ups.buscaminas.excepciones.CasillaYaDescubiertaException;
import ups.buscaminas.modelo.EstadoJuego;
import ups.buscaminas.modelo.Jugador;
import ups.buscaminas.modelo.Tablero;

/**
 *
 * @author Steeve
 */
public class GestorArchivoBinarioTest {

    private static final String ARCHIVO_PRUEBA = "test_partida_buscaminas.ser";

    @After
    public void limpiarArchivoTemporal() {
        File archivo = new File(ARCHIVO_PRUEBA);
        if (archivo.exists()) {
            archivo.delete();
        }
    }

    @Test
    public void testGuardarYCargarPartidaConservaTodoElEstado()
            throws IOException, ClassNotFoundException, CasillaYaDescubiertaException {
        boolean[][] mapa = new boolean[10][10];
        mapa[9][9] = true;

        Tablero tableroOriginal = new Tablero(mapa);
        tableroOriginal.descubrirCasilla(8, 8);
        tableroOriginal.alternarMarca(9, 9);

        Jugador jugadorOriginal = new Jugador("JugadorPrueba");
        jugadorOriginal.incrementarMovimientos();

        EstadoJuego estadoOriginal = new EstadoJuego(tableroOriginal, jugadorOriginal);
        IPersistencia gestor = new GestorArchivoBinario();

        gestor.guardarPartida(estadoOriginal, ARCHIVO_PRUEBA);
        EstadoJuego estadoCargado = gestor.cargarPartida(ARCHIVO_PRUEBA);

        assertNotNull("El estado recuperado no debe ser nulo", estadoCargado);
        assertEquals("JugadorPrueba", estadoCargado.getJugador().getNombre());
        assertEquals(1, estadoCargado.getJugador().getMovimientos());
        assertTrue(estadoCargado.getTablero().getCasilla(8, 8).isDescubierta());
        assertEquals('1', estadoCargado.getTablero().getCasilla(8, 8).obtenerSimboloConsola());
        assertTrue(estadoCargado.getTablero().getCasilla(9, 9).isMarcada());
    }

    @Test(expected = IOException.class)
    public void testCargarArchivoInexistenteLanzaIOException() throws IOException, ClassNotFoundException {
        IPersistencia gestor = new GestorArchivoBinario();
        gestor.cargarPartida("archivo_inexistente_999.ser");
    }
}
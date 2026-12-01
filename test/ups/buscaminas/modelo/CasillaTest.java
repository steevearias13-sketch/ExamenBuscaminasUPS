/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ups.buscaminas.modelo;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Steeve
 */
public class CasillaTest {

    @Test
    public void testEstadoInicialCasilla() {
        Casilla casilla = new CasillaSegura(0, 0);
        assertFalse("Toda casilla debe iniciar cubierta", casilla.isDescubierta());
        assertFalse("Toda casilla debe iniciar sin bandera", casilla.isMarcada());
        assertEquals("Cubierta y sin marca debe mostrar '-'", '-', casilla.obtenerSimboloConsola());
    }

    @Test
    public void testAlternarMarcaEnCasillaCubierta() {
        Casilla casilla = new CasillaMina(2, 3);
        casilla.alternarMarca();
        assertTrue(casilla.isMarcada());
        assertEquals("Marcada debe mostrar 'F'", 'F', casilla.obtenerSimboloConsola());

        casilla.alternarMarca();
        assertFalse(casilla.isMarcada());
        assertEquals("Al desmarcar vuelve a '-'", '-', casilla.obtenerSimboloConsola());
    }

    @Test
    public void testPolimorfismoCasillaMina() {
        Casilla mina = new CasillaMina(1, 1);
        assertTrue(mina.esMina());
        mina.descubrir();
        assertTrue(mina.isDescubierta());
        assertEquals("Una mina descubierta debe mostrar 'X'", 'X', mina.obtenerSimboloConsola());
    }

    @Test
    public void testPolimorfismoCasillaSeguraVacia() {
        CasillaSegura segura = new CasillaSegura(4, 5);
        assertFalse(segura.esMina());
        segura.descubrir();
        assertEquals("Casilla sin minas vecinas debe mostrar 'V'", 'V', segura.obtenerSimboloConsola());
    }

    @Test
    public void testPolimorfismoCasillaSeguraConMinasVecinas() {
        CasillaSegura segura = new CasillaSegura(4, 5);
        segura.setMinasAlrededor(3);
        segura.descubrir();
        assertEquals("Debe mostrar el número de minas adyacentes", '3', segura.obtenerSimboloConsola());
    }
}
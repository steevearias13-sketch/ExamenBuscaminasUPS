/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.controlador;

import java.io.IOException;
import java.util.InputMismatchException;
import ups.buscaminas.excepciones.CasillaYaDescubiertaException;
import ups.buscaminas.modelo.EstadoJuego;
import ups.buscaminas.modelo.Jugador;
import ups.buscaminas.modelo.Tablero;
import ups.buscaminas.persistencia.IPersistencia;
import ups.buscaminas.vista.ConsolaVista;

/**
 *
 * @author Steeve
 */

// Capa Controlador (MVC): Coordina la interacción entre la Vista, el Modelo y la Persistencia, gestionando excepciones y flujo de partida
public class JuegoController {

    private static final String RUTA_GUARDADO = "partida_buscaminas.ser";

    private final ConsolaVista vista;
    private final IPersistencia persistencia;
    private Tablero tablero;
    private Jugador jugador;

    public JuegoController(ConsolaVista vista, IPersistencia persistencia) {
        this.vista = vista;
        this.persistencia = persistencia;
    }

    public void iniciar() {
        vista.mostrarBienvenida();
        boolean salir = false;

        while (!salir) {
            try {
                int opcion = vista.mostrarMenuPrincipal();
                switch (opcion) {
                    case 1:
                        iniciarNuevaPartida();
                        break;
                    case 2:
                        cargarPartidaGuardada();
                        break;
                    case 3:
                        salir = true;
                        vista.mostrarMensaje("¡Gracias por jugar Buscaminas! Hasta pronto.");
                        break;
                    default:
                        vista.mostrarError("Opción no válida. Elija entre 1 y 3.");
                }
            } catch (InputMismatchException e) {
                vista.mostrarError("Entrada inválida: debe ingresar un número entero.");
            }
        }
    }

    private void iniciarNuevaPartida() {
        String nombre = vista.solicitarNombreJugador();
        this.jugador = new Jugador(nombre);
        this.tablero = new Tablero();
        ejecutarBucleDeJuego();
    }

    private void cargarPartidaGuardada() {
        try {
            EstadoJuego estado = persistencia.cargarPartida(RUTA_GUARDADO);
            this.tablero = estado.getTablero();
            this.jugador = estado.getJugador();
            vista.mostrarMensaje("Partida cargada correctamente. ¡Bienvenido de nuevo, " + jugador.getNombre() + "!");
            ejecutarBucleDeJuego();
        } catch (IOException | ClassNotFoundException e) {
            vista.mostrarError("No se pudo cargar ninguna partida guardada (" + e.getMessage() + ").");
        }
    }

    private void ejecutarBucleDeJuego() {
        boolean regresarAlMenu = false;

        while (!tablero.isJuegoTerminado() && !regresarAlMenu) {
            vista.mostrarTablero(tablero, jugador);
            try {
                int accion = vista.mostrarMenuTurno();
                switch (accion) {
                    case 1:
                        procesarDescubrir();
                        break;
                    case 2:
                        procesarMarcar();
                        break;
                    case 3:
                        guardarPartida();
                        regresarAlMenu = true;
                        break;
                    case 4:
                        regresarAlMenu = true;
                        vista.mostrarMensaje("Partida abandonada.");
                        break;
                    default:
                        vista.mostrarError("Acción inválida. Seleccione entre 1 y 4.");
                }
            } catch (InputMismatchException e) {
                vista.mostrarError("Debe ingresar un número para seleccionar la acción.");
            } catch (ArrayIndexOutOfBoundsException e) {
                vista.mostrarError("Coordenada fuera de rango. Use filas A-J y columnas 1-10 (ej. B4).");
            } catch (CasillaYaDescubiertaException e) {
                vista.mostrarError(e.getMessage());
            }
        }

        if (tablero.isJuegoTerminado()) {
            vista.mostrarTablero(tablero, jugador);
            if (tablero.isVictoria()) {
                vista.mostrarMensaje("¡FELICIDADES " + jugador.getNombre().toUpperCase()
                        + "! Descubriste todas las casillas seguras en " + jugador.getMovimientos() + " movimientos.");
            } else {
                vista.mostrarMensaje("¡BOOM! Pisaste una mina. Fin del juego.");
            }
        }
    }

    private void procesarDescubrir() throws CasillaYaDescubiertaException {
        int[] coords = solicitarYConvertirCoordenada();
        if (tablero.getCasilla(coords[0], coords[1]).isMarcada()) {
            vista.mostrarError("La casilla está marcada con bandera (F). Desmárcala primero si deseas abrirla.");
            return;
        }
        tablero.descubrirCasilla(coords[0], coords[1]);
        jugador.incrementarMovimientos();
    }

    private void procesarMarcar() throws CasillaYaDescubiertaException {
        int[] coords = solicitarYConvertirCoordenada();
        tablero.alternarMarca(coords[0], coords[1]);
        jugador.incrementarMovimientos();
    }

    private void guardarPartida() {
        try {
            EstadoJuego estado = new EstadoJuego(tablero, jugador);
            persistencia.guardarPartida(estado, RUTA_GUARDADO);
            vista.mostrarMensaje("Partida guardada exitosamente en '" + RUTA_GUARDADO + "'.");
        } catch (IOException e) {
            vista.mostrarError("Error al guardar la partida: " + e.getMessage());
        }
    }

    /**
     * Aplica el principio DRY reutilizando la conversión de texto (ej. "A5")
     * a índices de matriz [fila, columna] para todas las acciones.
     */
    private int[] solicitarYConvertirCoordenada() {
        String entrada = vista.solicitarCoordenada().trim().toUpperCase();
        if (entrada.length() < 2 || entrada.length() > 3) {
            throw new ArrayIndexOutOfBoundsException("Longitud de coordenada inválida.");
        }

        char letraFila = entrada.charAt(0);
        int fila = letraFila - 'A';

        int columna;
        try {
            columna = Integer.parseInt(entrada.substring(1)) - 1;
        } catch (NumberFormatException e) {
            throw new ArrayIndexOutOfBoundsException("El número de columna no es válido.");
        }

        if (!tablero.esCoordenadaValida(fila, columna)) {
            throw new ArrayIndexOutOfBoundsException("Coordenada fuera del tablero 10x10.");
        }

        return new int[]{fila, columna};
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.vista;

import java.util.InputMismatchException;
import java.util.Scanner;
import ups.buscaminas.modelo.Jugador;
import ups.buscaminas.modelo.Tablero;

/**
 *
 * @author Steeve
 */
// Capa Vista (MVC): Gestiona exclusivamente la entrada y salida de datos por consola, manteniendo la interfaz desacoplada de la lógica del juego
public class ConsolaVista {

    private final Scanner scanner;

    public ConsolaVista() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarBienvenida() {
        System.out.println("=========================================");
        System.out.println("       BUSCAMINAS EN CONSOLA - UPS       ");
        System.out.println("=========================================");
    }

    public int mostrarMenuPrincipal() {
        System.out.println("\n--- MENÚ PRINCIPAL ---");
        System.out.println("1. Nueva partida");
        System.out.println("2. Cargar partida guardada");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción: ");
        return leerEntero();
    }

    public String solicitarNombreJugador() {
        System.out.print("Ingrese su nombre de jugador: ");
        return scanner.nextLine();
    }

    public void mostrarTablero(Tablero tablero, Jugador jugador) {
        System.out.println("\nJugador: " + jugador.getNombre()
                + " | Movimientos: " + jugador.getMovimientos()
                + " | Descubiertas: " + tablero.getCasillasSegurasDescubiertas() + "/90");
        System.out.println("Leyenda: [-] Cubierta  [F] Marca  [V] Vacía  [1-8] Minas cerca  [X] Mina\n");

        // Encabezado de columnas (1 al 10)
        System.out.print("    ");
        for (int c = 1; c <= Tablero.COLUMNAS; c++) {
            System.out.printf("%-3d", c);
        }
        System.out.println();
        System.out.println("   ---------------------------------");

        // Filas (A hasta J)
        for (int f = 0; f < Tablero.FILAS; f++) {
            char letraFila = (char) ('A' + f);
            System.out.printf("%c | ", letraFila);
            for (int c = 0; c < Tablero.COLUMNAS; c++) {
                char simbolo = tablero.getCasilla(f, c).obtenerSimboloConsola();
                System.out.printf("%-3c", simbolo);
            }
            System.out.println();
        }
        System.out.println();
    }

    public int mostrarMenuTurno() {
        System.out.println("Acciones disponibles:");
        System.out.println("1. Descubrir casilla");
        System.out.println("2. Marcar / Desmarcar sospecha de mina (F)");
        System.out.println("3. Guardar partida y volver al menú");
        System.out.println("4. Abandonar partida");
        System.out.print("Elija una acción: ");
        return leerEntero();
    }

    public String solicitarCoordenada() {
        System.out.print("Ingrese coordenada (ej. A5, C10): ");
        return scanner.nextLine();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String error) {
        System.out.println("[ERROR] " + error);
    }

    private int leerEntero() {
        try {
            int valor = scanner.nextInt();
            scanner.nextLine(); // Limpiar el salto de línea residual
            return valor;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Limpiar entrada inválida del búfer
            throw e;
        }
    }
}
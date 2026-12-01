/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.modelo;

import java.io.Serializable;
import java.util.Random;
import ups.buscaminas.excepciones.CasillaYaDescubiertaException;

/**
 *
 * @author Steeve
 */

// Gestiona la matriz de 10x10 casillas, la distribución de minas, el revelado en cascada y las condiciones de victoria o derrota
public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int FILAS = 10;
    public static final int COLUMNAS = 10;
    public static final int MINAS_ESTANDAR = 10;

    private final Casilla[][] casillas;
    private int totalMinas;
    private int casillasSegurasDescubiertas;
    private boolean juegoTerminado;
    private boolean victoria;

    /**
     * Constructor estándar: crea un tablero de 10x10 con 10 minas aleatorias.
     */
    public Tablero() {
        this.casillas = new Casilla[FILAS][COLUMNAS];
        this.totalMinas = MINAS_ESTANDAR;
        this.casillasSegurasDescubiertas = 0;
        this.juegoTerminado = false;
        this.victoria = false;
        inicializarAleatorio();
    }

    /**
     * Constructor parametrizado: permite definir posiciones exactas de minas
     * (útil para pruebas unitarias determinísticas).
     */
    public Tablero(boolean[][] mapaMinas) {
        if (mapaMinas == null || mapaMinas.length != FILAS || mapaMinas[0].length != COLUMNAS) {
            throw new IllegalArgumentException("El mapa debe ser exactamente de 10x10.");
        }
        this.casillas = new Casilla[FILAS][COLUMNAS];
        this.casillasSegurasDescubiertas = 0;
        this.juegoTerminado = false;
        this.victoria = false;
        inicializarDesdeMapa(mapaMinas);
    }

    private void inicializarAleatorio() {
        // 1. Llenar inicialmente con casillas seguras
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                casillas[f][c] = new CasillaSegura(f, c);
            }
        }

        // 2. Colocar 10 minas en posiciones aleatorias sin repetir
        Random random = new Random();
        int minasColocadas = 0;
        while (minasColocadas < MINAS_ESTANDAR) {
            int f = random.nextInt(FILAS);
            int c = random.nextInt(COLUMNAS);
            if (!casillas[f][c].esMina()) {
                casillas[f][c] = new CasillaMina(f, c);
                minasColocadas++;
            }
        }

        // 3. Calcular números de adyacencia
        calcularMinasAlrededor();
    }

    private void inicializarDesdeMapa(boolean[][] mapaMinas) {
        int contadorMinas = 0;
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (mapaMinas[f][c]) {
                    casillas[f][c] = new CasillaMina(f, c);
                    contadorMinas++;
                } else {
                    casillas[f][c] = new CasillaSegura(f, c);
                }
            }
        }
        this.totalMinas = contadorMinas;
        calcularMinasAlrededor();
    }

    private void calcularMinasAlrededor() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (!casillas[f][c].esMina()) {
                    int vecinas = contarMinasVecinas(f, c);
                    ((CasillaSegura) casillas[f][c]).setMinasAlrededor(vecinas);
                }
            }
        }
    }

    private int contarMinasVecinas(int fila, int col) {
        int contador = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }
                int nf = fila + df;
                int nc = col + dc;
                if (esCoordenadaValida(nf, nc) && casillas[nf][nc].esMina()) {
                    contador++;
                }
            }
        }
        return contador;
    }

    /**
     * Descubre la casilla indicada. Si es una mina, termina en derrota.
     * Si está vacía (0 minas vecinas), expande recursivamente.
     */
    public void descubrirCasilla(int fila, int col) throws CasillaYaDescubiertaException {
        validarCoordenada(fila, col);

        if (juegoTerminado) {
            return;
        }

        Casilla seleccionada = casillas[fila][col];

        if (seleccionada.isDescubierta()) {
            throw new CasillaYaDescubiertaException("La casilla seleccionada ya fue descubierta.");
        }

        // Si tiene bandera, se protege al jugador de descubrirla por error
        if (seleccionada.isMarcada()) {
            return;
        }

        if (seleccionada.esMina()) {
            seleccionada.descubrir();
            juegoTerminado = true;
            victoria = false;
            revelarTodasLasMinas();
            return;
        }

        descubrirRecursivo(fila, col);

        int totalSeguras = (FILAS * COLUMNAS) - totalMinas;
        if (casillasSegurasDescubiertas == totalSeguras) {
            juegoTerminado = true;
            victoria = true;
        }
    }

    private void descubrirRecursivo(int fila, int col) {
        if (!esCoordenadaValida(fila, col)) {
            return;
        }

        Casilla actual = casillas[fila][col];
        if (actual.isDescubierta() || actual.isMarcada() || actual.esMina()) {
            return;
        }

        actual.descubrir();
        casillasSegurasDescubiertas++;

        if (actual instanceof CasillaSegura) {
            CasillaSegura segura = (CasillaSegura) actual;
            if (segura.getMinasAlrededor() == 0) {
                for (int df = -1; df <= 1; df++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        if (df != 0 || dc != 0) {
                            descubrirRecursivo(fila + df, col + dc);
                        }
                    }
                }
            }
        }
    }

    /**
     * Coloca o quita una bandera ('F') en una casilla cubierta.
     */
    public void alternarMarca(int fila, int col) throws CasillaYaDescubiertaException {
        validarCoordenada(fila, col);
        Casilla seleccionada = casillas[fila][col];
        if (seleccionada.isDescubierta()) {
            throw new CasillaYaDescubiertaException("No puedes marcar una casilla que ya está descubierta.");
        }
        seleccionada.alternarMarca();
    }

    private void revelarTodasLasMinas() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (casillas[f][c].esMina()) {
                    casillas[f][c].descubrir();
                }
            }
        }
    }

    private void validarCoordenada(int fila, int col) {
        if (!esCoordenadaValida(fila, col)) {
            throw new ArrayIndexOutOfBoundsException(
                "Coordenada fuera de los límites del tablero (10x10): [" + fila + "," + col + "]"
            );
        }
    }

    public boolean esCoordenadaValida(int fila, int col) {
        return fila >= 0 && fila < FILAS && col >= 0 && col < COLUMNAS;
    }

    public Casilla getCasilla(int fila, int col) {
        validarCoordenada(fila, col);
        return casillas[fila][col];
    }

    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }

    public boolean isVictoria() {
        return victoria;
    }

    public int getCasillasSegurasDescubiertas() {
        return casillasSegurasDescubiertas;
    }
}
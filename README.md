# Buscaminas en Consola - Programación Orientada a Objetos (UPS)

Implementación en consola del clásico juego **Buscaminas (10×10 con 10 minas)** desarrollado en Java bajo el patrón arquitectónico **Modelo-Vista-Controlador (MVC)**, aplicando principios **SOLID**, técnicas de código limpio (**DRY** y **KISS**), manejo de excepciones personalizadas, persistencia binaria mediante serialización y Desarrollo Guiado por Pruebas (**TDD** con JUnit 4).

---

## Arquitectura y Diagrama de Clases UML

El proyecto está organizado en cinco paquetes con separación estricta de responsabilidades:

* `ups.buscaminas.modelo`: Lógica de dominio pura (`Casilla`, `CasillaMina`, `CasillaSegura`, `Tablero`, `Jugador`, `EstadoJuego`).
* `ups.buscaminas.excepciones`: Excepciones de reglas de negocio (`CasillaYaDescubiertaException`).
* `ups.buscaminas.persistencia`: Contrato e implementación de serialización binaria (`IPersistencia`, `GestorArchivoBinario`).
* `ups.buscaminas.vista`: Interfaz de entrada y salida en consola (`ConsolaVista`).
* `ups.buscaminas.controlador`: Orquestación de flujo y validación de entradas (`JuegoController`, `Main`).

```mermaid
classDiagram
    class Casilla {
        <<abstract>>
        -int fila
        -int columna
        -boolean descubierta
        -boolean marcada
        +descubrir() void
        +alternarMarca() void
        +obtenerSimboloConsola() char
        +esMina()* boolean
        #obtenerSimboloDescubierto()* char
    }

    class CasillaMina {
        +esMina() boolean
        #obtenerSimboloDescubierto() char
    }

    class CasillaSegura {
        -int minasAlrededor
        +getMinasAlrededor() int
        +setMinasAlrededor(int) void
        +esMina() boolean
        #obtenerSimboloDescubierto() char
    }

    class Tablero {
        +int FILAS = 10
        +int COLUMNAS = 10
        +int MINAS_ESTANDAR = 10
        -Casilla[][] casillas
        -int casillasSegurasDescubiertas
        -boolean juegoTerminado
        -boolean victoria
        +descubrirCasilla(int, int) void
        +alternarMarca(int, int) void
        +esCoordenadaValida(int, int) boolean
    }

    class Jugador {
        -String nombre
        -int movimientos
        +incrementarMovimientos() void
    }

    class EstadoJuego {
        -Tablero tablero
        -Jugador jugador
    }

    class IPersistencia {
        <<interface>>
        +guardarPartida(EstadoJuego, String) void
        +cargarPartida(String) EstadoJuego
    }

    class GestorArchivoBinario {
        +guardarPartida(EstadoJuego, String) void
        +cargarPartida(String) EstadoJuego
    }

    class ConsolaVista {
        -Scanner scanner
        +mostrarMenuPrincipal() int
        +mostrarTablero(Tablero, Jugador) void
        +mostrarMenuTurno() int
        +solicitarCoordenada() String
    }

    class JuegoController {
        -ConsolaVista vista
        -IPersistencia persistencia
        -Tablero tablero
        -Jugador jugador
        +iniciar() void
    }

    class CasillaYaDescubiertaException {
        +CasillaYaDescubiertaException(String)
    }

    Casilla <|-- CasillaMina
    Casilla <|-- CasillaSegura
    Tablero "1" *-- "100" Casilla : contiene
    EstadoJuego "1" --> "1" Tablero
    EstadoJuego "1" --> "1" Jugador
    IPersistencia <|.. GestorArchivoBinario
    JuegoController --> ConsolaVista
    JuegoController --> IPersistencia
    JuegoController --> Tablero
    JuegoController --> Jugador
    Tablero ..> CasillaYaDescubiertaException : lanza

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.persistencia;

import java.io.IOException;
import ups.buscaminas.modelo.EstadoJuego;

/**
 *
 * @author Steeve
 */

// Contrato que define las operaciones de almacenamiento de partidas
public interface IPersistencia {
    void guardarPartida(EstadoJuego estado, String rutaArchivo) throws IOException;
    EstadoJuego cargarPartida(String rutaArchivo) throws IOException, ClassNotFoundException;
}
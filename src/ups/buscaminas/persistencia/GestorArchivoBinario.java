/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.persistencia;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import ups.buscaminas.modelo.EstadoJuego;

/**
 *
 * @author Steeve
 */

// Implementamos el guardado y recuperación de partidas usando serialización binaria estándar de Java (ObjectOutputStream / ObjectInputStream)
public class GestorArchivoBinario implements IPersistencia {

    @Override
    public void guardarPartida(EstadoJuego estado, String rutaArchivo) throws IOException {
        if (estado == null) {
            throw new IllegalArgumentException("El estado del juego no puede ser nulo.");
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            oos.writeObject(estado);
        }
    }

    @Override
    public EstadoJuego cargarPartida(String rutaArchivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaArchivo))) {
            return (EstadoJuego) ois.readObject();
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.buscaminas.controlador;

import ups.buscaminas.persistencia.GestorArchivoBinario;
import ups.buscaminas.persistencia.IPersistencia;
import ups.buscaminas.vista.ConsolaVista;

/**
 *
 * @author Steeve
 */
public class Main {

    public static void main(String[] args) {
        ConsolaVista vista = new ConsolaVista();
        IPersistencia persistencia = new GestorArchivoBinario();
        JuegoController controlador = new JuegoController(vista, persistencia);
        controlador.iniciar();
    }
}

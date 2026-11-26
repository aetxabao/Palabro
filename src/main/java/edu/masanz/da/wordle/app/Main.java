package edu.masanz.da.wordle.app;

import edu.masanz.da.wordle.model.Partida;

public class Main {

    static void main() {

        Partida partida = new Partida();

        partida.inicializar();

        partida.jugar();

        partida.terminar();

    }

}

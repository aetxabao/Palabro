package edu.masanz.da.wordle.model;

import edu.masanz.da.wordle.gui.GUI;
import edu.masanz.da.wordle.util.Util;

public class Partida {

    private static final int NUMERO_INTENTOS = 6;

    private String palabraSecreta;
    private boolean ganada;

    public void inicializar() {
        palabraSecreta = Util.obtenerPalabraSecreta();
        ganada = false;
        GUI.mostrarIntro();
    }

    public void jugar() {
        for (int i = 0; i < NUMERO_INTENTOS; i++) {
            String palabraUsuario = GUI.obtenerPalabraUsuario();
            boolean resultado = comparar(palabraSecreta, palabraUsuario);
            if (resultado) {
                ganada = true;
                break;
            }
        }
    }

    private boolean comparar(String palabraSecreta, String palabraUsuario) {
        boolean iguales = true;
        int tam = palabraSecreta.length();
        for (int i = 0; i < tam; i++) {
            char letraPalabraSecreta = palabraSecreta.charAt(i);
            char letraPalabraUsuario = ' ';
            try {
                letraPalabraUsuario = palabraUsuario.charAt(i);
            }catch (Exception e) { }
            if (letraPalabraUsuario == letraPalabraSecreta) {
                GUI.mostrarLetraAcierto(letraPalabraUsuario);
            //} else if (palabraSecreta.indexOf(letraPalabraUsuario) != -1) {
            } else if (palabraSecreta.contains(letraPalabraUsuario + "")) {
                GUI.mostrarLetraExiste(letraPalabraUsuario);
                iguales = false;
            } else {
                GUI.mostrarLetraNoExiste(letraPalabraUsuario);
                iguales = false;
            }
        }
        GUI.mostrarLineaDeAbajo(palabraSecreta);
        return iguales;
    }

    public void terminar() {
        if (ganada) {
            GUI.mostrarHasGanado();
        } else {
            GUI.mostrarHasPerdido();
            GUI.mostrarPalabraSecreta(palabraSecreta);
        }
    }

    static void main() {
        String palabra = "CASAS";

//        System.out.println( palabra.indexOf('A') != -1 );
//        System.out.println( palabra.indexOf('B') != -1 );

        System.out.println(palabra.contains('A' + ""));
        System.out.println(palabra.contains('B' + ""));
    }

}

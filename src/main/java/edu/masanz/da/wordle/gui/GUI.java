package edu.masanz.da.wordle.gui;

import java.util.Scanner;

public class GUI {

    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String CIAN = "\u001B[36m";
    public static final String BLANCO = "\u001B[37m";

    private static Scanner scanner = new Scanner(System.in);

    public static void mostrarIntro() {
        System.out.println("WORDLE");
    }

    public static void mostrarHasGanado() {
        System.out.println("Has ganado!!!");
    }

    public static void mostrarHasPerdido() {
        System.out.println("Has perdido :(");
    }

    public static void mostrarPalabraSecreta(String palabra) {
        System.out.print(palabra);
        mostrarLineaDeAbajo(palabra);
    }

    public static void mostrarLineaDeAbajo(String palabra) {
        int tamanoPalabra = palabra.length();
        System.out.println();
        System.out.println("-".repeat(tamanoPalabra));
    }

    public static String obtenerPalabraUsuario() {
        System.out.println("Dame palabra:");
        return scanner.nextLine().trim().toUpperCase();
    }

    public static void mostrarLetraAcierto(char c) {
        System.out.print(VERDE + c + RESET);
    }

    public static void mostrarLetraExiste(char c) {
        System.out.print(AMARILLO + c + RESET);
    }

    public static void mostrarLetraNoExiste(char c) {
        System.out.print(ROJO + c + RESET);
    }

    static void main() {
        mostrarLetraAcierto('A');
        mostrarLetraExiste('B');
        mostrarLetraNoExiste('C');
    }

}

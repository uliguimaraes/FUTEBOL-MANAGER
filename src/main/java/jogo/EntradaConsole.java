package jogo;

import java.util.Scanner;

/**
 * Centraliza a leitura do console para evitar varios Scanners sobre System.in.
 */
public final class EntradaConsole {

    public static final Scanner SCANNER = new Scanner(System.in);

    private EntradaConsole() {
    }
}

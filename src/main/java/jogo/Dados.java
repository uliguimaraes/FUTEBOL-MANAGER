package jogo;

import java.util.Random;

public class Dados {

    private Random random;

    public Dados() {
        this.random = new Random();
    }

    public Dados(long semente) {
        this.random = new Random(semente);
    }

    public int[] lancarDados() {
        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        System.out.println("\n=== LANCAMENTO DOS DADOS ===");
        System.out.println("Dado 1: " + dado1);
        System.out.println("Dado 2: " + dado2);
        System.out.println("Total: " + (dado1 + dado2));
        return new int[]{dado1, dado2};
    }

    public int lancar() {
        int[] dados = lancarDados();
        return dados[0] + dados[1];
    }}
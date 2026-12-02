
package estruturas;

import modelo.Jogador;

public class FilaJogadores {

    private NoJogador inicio;
    private NoJogador fim;
    private int quantidade;

    public FilaJogadores() {
        this.inicio = null;
        this.fim = null;
        this.quantidade = 0;
    }

    // Adiciona jogador no final da fila
    public void adicionar(Jogador jogador) {

        if (jogador == null || jogador.isEliminado()) {
            return;
        }

        NoJogador novoNo = new NoJogador(jogador);

        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.setProximo(novoNo);
            fim = novoNo;
        }

        quantidade++;
    }

    // Remove e retorna o primeiro jogador
    public Jogador remover() {

        if (estaVazia()) {
            return null;
        }

        Jogador jogador = inicio.getJogador();

        inicio = inicio.getProximo();
        quantidade--;

        if (inicio == null) {
            fim = null;
        }

        return jogador;
    }

    // Retorna o primeiro jogador sem remover
    public Jogador consultarProximo() {

        if (estaVazia()) {
            return null;
        }

        return inicio.getJogador();
    }

    // Verifica se a fila está vazia
    public boolean estaVazia() {
        return inicio == null;
    }

    // Retorna a quantidade de jogadores
    public int getQuantidade() {
        return quantidade;
    }

    // Exibe os jogadores na ordem da fila
    public void exibirFila() {

        if (estaVazia()) {
            System.out.println("Fila de jogadores vazia.");
            return;
        }

        System.out.println("\n===== ORDEM DOS JOGADORES =====");

        NoJogador atual = inicio;

        while (atual != null) {

            Jogador jogador = atual.getJogador();

            if (!jogador.isEliminado()) {
                System.out.println("- " + jogador.getNome());
            }

            atual = atual.getProximo();
        }
    }

    public int contarJogadoresAtivos() {

        int total = 0;
        NoJogador atual = inicio;

        while (atual != null) {

            Jogador jogador = atual.getJogador();

            if (jogador != null && !jogador.isEliminado() && !jogador.isNaSerieB()) {
                total++;
            }

            atual = atual.getProximo();
        }

        return total;
    }

}


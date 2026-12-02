package estruturas;

import modelo.Jogador;

/** Fila manual dos jogadores que estao temporariamente na Serie B. */
public class FilaRebaixados {

    private NoJogador inicio;
    private NoJogador fim;
    private int quantidade;

    public void adicionar(Jogador jogador) {
        if (jogador == null || !jogador.isNaSerieB() || contem(jogador)) return;
        NoJogador novo = new NoJogador(jogador);
        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            fim = novo;
        }
        quantidade++;
    }

    public boolean remover(Jogador jogador) {
        NoJogador anterior = null;
        NoJogador atual = inicio;
        while (atual != null) {
            if (atual.getJogador() == jogador) {
                if (anterior == null) inicio = atual.getProximo();
                else anterior.setProximo(atual.getProximo());
                if (fim == atual) fim = anterior;
                quantidade--;
                return true;
            }
            anterior = atual;
            atual = atual.getProximo();
        }
        return false;
    }

    public boolean contem(Jogador jogador) {
        NoJogador atual = inicio;
        while (atual != null) {
            if (atual.getJogador() == jogador) return true;
            atual = atual.getProximo();
        }
        return false;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void exibirFila() {
        System.out.println("\n===== FILA DA SERIE B =====");
        if (inicio == null) {
            System.out.println("Nenhum jogador rebaixado.");
            return;
        }
        NoJogador atual = inicio;
        while (atual != null) {
            Jogador jogador = atual.getJogador();
            System.out.println("- " + jogador.getNome()
                    + " | tentativas: " + jogador.getTentativasSerieB() + "/3");
            atual = atual.getProximo();
        }
    }
}

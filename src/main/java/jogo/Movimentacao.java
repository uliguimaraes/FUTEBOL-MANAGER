
package jogo;

import modelo.Jogador;
import estruturas.No;

public class Movimentacao {

    private final double patrocinio;
    private Tabuleiro tabuleiro;

    public Movimentacao(Tabuleiro tabuleiro) {
        this(tabuleiro, 100_000.0);
    }

    public Movimentacao(Tabuleiro tabuleiro, double patrocinio) {
        this.tabuleiro = tabuleiro;
        this.patrocinio = patrocinio > 0 ? patrocinio : 100_000.0;
    }

    public void avancar(Jogador jogador, int quantidadeCasas) {

        if (!validarMovimento(jogador, quantidadeCasas)) {
            return;
        }

        inicializarPosicao(jogador);

        for (int i = 0; i < quantidadeCasas; i++) {

            No proximo = jogador.getPosicaoAtual().getProximo();

            jogador.setPosicaoAtual(proximo);

            // Verifica se passou pela casa Inicio
            if (proximo == tabuleiro.getLista().getInicio()) {

                if (jogador.getVoltasPendentes() > 0) {
                    jogador.removerVoltaPendente();

                    System.out.println(
                            jogador.getNome()
                                    + " passou pelo Inicio, mas nao recebeu patrocinio."
                    );

                } else {
                    jogador.adicionarTemporada();
                    jogador.adicionarSaldo(patrocinio);

                    System.out.println(
                            jogador.getNome()
                                    + " completou uma temporada e recebeu R$ "
                                    + patrocinio
                    );
                }
            }
        }

        exibirPosicao(jogador);
    }

    public void retroceder(Jogador jogador, int quantidadeCasas) {

        if (!validarMovimento(jogador, quantidadeCasas)) {
            return;
        }

        inicializarPosicao(jogador);

        for (int i = 0; i < quantidadeCasas; i++) {

            // Verifica se esta saindo do Inicio para tras
            if (jogador.getPosicaoAtual()
                    == tabuleiro.getLista().getInicio()) {

                jogador.adicionarVoltaPendente();
            }

            No anterior = jogador.getPosicaoAtual().getAnterior();

            jogador.setPosicaoAtual(anterior);
        }

        exibirPosicao(jogador);
    }

    private boolean validarMovimento(
            Jogador jogador,
            int quantidadeCasas) {

        if (jogador == null || jogador.isEliminado()) {
            System.out.println("Jogador invalido ou eliminado!");
            return false;
        }

        if (quantidadeCasas < 0) {
            System.out.println("Quantidade de casas invalida!");
            return false;
        }

        if (tabuleiro == null || tabuleiro.getLista().estaVazia()) {
            System.out.println("Tabuleiro vazio!");
            return false;
        }

        return true;
    }

    private void inicializarPosicao(Jogador jogador) {

        if (jogador.getPosicaoAtual() == null) {
            jogador.setPosicaoAtual(tabuleiro.getLista().getInicio());
        }
    }

    private void exibirPosicao(Jogador jogador) {

        System.out.println("Posicao atual: "
                + jogador.getPosicaoAtual().getCasa().getNome());

        System.out.println("Saldo: R$ " + jogador.getSaldo());

        System.out.println("Temporadas completas: "
                + jogador.getTemporadasCompletas());

        System.out.println("Voltas pendentes: "
                + jogador.getVoltasPendentes());
    }
}

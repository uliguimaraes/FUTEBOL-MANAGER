
package jogo;

import modelo.Jogador;

public class ControlePartida {

    private final ConfiguracaoJogo configuracao;

    private GerenciadorPartida gerenciador;
    private Tabuleiro tabuleiro;
    private int rodadaAtual;

    public ControlePartida(Tabuleiro tabuleiro) {
        this(tabuleiro, new ConfiguracaoJogo());
    }

    public ControlePartida(Tabuleiro tabuleiro, ConfiguracaoJogo configuracao) {
        this.tabuleiro = tabuleiro;
        this.configuracao = configuracao;
        this.gerenciador = new GerenciadorPartida(tabuleiro, configuracao);
        this.rodadaAtual = 0;
    }

    public void adicionarJogador(Jogador jogador) {
        gerenciador.adicionarJogador(jogador);
    }

    public void iniciar() {

        if (gerenciador.getQuantidadeJogadoresAtivos() < 2) {
            System.out.println("A partida precisa de pelo menos dois jogadores.");
            return;
        }

        while (rodadaAtual < configuracao.getLimiteRodadas()
                && gerenciador.getQuantidadeJogadoresAtivos() > 1) {

            rodadaAtual++;

            System.out.println("\n================================");
            System.out.println("          RODADA " + rodadaAtual);
            System.out.println("================================");

            gerenciador.executarRodadaOficial(rodadaAtual);
        }

        finalizar();
    }

    public void iniciar(int resultadoDados) {

        if (gerenciador.getQuantidadeJogadoresAtivos() < 2) {
            System.out.println("A partida precisa de pelo menos dois jogadores.");
            return;
        }

        while (rodadaAtual < configuracao.getLimiteRodadas()
                && gerenciador.getQuantidadeJogadoresAtivos() > 1) {

            rodadaAtual++;

            System.out.println("\n================================");
            System.out.println("          RODADA " + rodadaAtual);
            System.out.println("================================");

            gerenciador.executarRodadaOficial(
                    rodadaAtual, resultadoDados);
        }

        finalizar();
    }

    private void finalizar() {

        System.out.println("\n================================");
        System.out.println("        FIM DA PARTIDA");
        System.out.println("================================");

        System.out.println("Rodadas realizadas: " + rodadaAtual);

        if (gerenciador.getQuantidadeJogadoresAtivos() <= 1) {
            System.out.println("A partida terminou porque restou apenas um jogador ativo.");
        } else {
            System.out.println("A partida chegou ao limite de rodadas.");
        }

        System.out.println("\n===== HISTORICO FINAL =====");
        gerenciador.exibirHistorico();

        System.out.println("\n===== CLASSIFICACAO FINAL =====");

        RelatorioFinal relatorio = new RelatorioFinal();

        relatorio.gerar(
                gerenciador.getTodosJogadores(),
                tabuleiro.getClubes()
        );

        System.out.println("\n===== JOGADORES ATIVOS =====");
        gerenciador.exibirFila();
        gerenciador.exibirFilaRebaixados();
    }
}

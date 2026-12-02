
package jogo;

import modelo.Jogador;
import modelo.Casa;
import estruturas.No;
import estruturas.FilaHistorico;

public class Turno {

    private Movimentacao movimentacao;
    private ProcessadorCasas processador;
    private Dados dados;
    private FilaHistorico historico;

    private int rodada;

    public Turno(Tabuleiro tabuleiro) {
        this(tabuleiro, new ConfiguracaoJogo());
    }

    public Turno(Tabuleiro tabuleiro, ConfiguracaoJogo configuracao) {
        this.movimentacao = new Movimentacao(tabuleiro, configuracao.getPatrocinioPorVolta());
        this.processador = new ProcessadorCasas(movimentacao);
        this.dados = configuracao.possuiSementeConfigurada()
                ? new Dados(configuracao.getSementeAleatoria()) : new Dados();
        this.historico = new FilaHistorico(configuracao.getLimiteHistorico());

        this.rodada = 0;
    }


    public void definirJogadoresParticipantes(java.util.List<Jogador> jogadores) {
        processador.definirJogadoresParticipantes(jogadores);
    }

    public void executar(Jogador jogador, int resultadoDados) {
        executar(jogador, resultadoDados, rodada + 1);
    }

    public void executar(Jogador jogador, int resultadoDados, int numeroRodada) {

        if (jogador == null || jogador.isEliminado()) {
            return;
        }

        if (resultadoDados < 2 || resultadoDados > 12) {
            System.out.println("Resultado dos dados invalido.");
            return;
        }

        rodada = numeroRodada;

        System.out.println("\n===== RODADA " + rodada + " =====");
        System.out.println("Vez de: " + jogador.getNome());
        System.out.println("Resultado dos dados: " + resultadoDados);

        movimentacao.avancar(jogador, resultadoDados);

        No posicao = jogador.getPosicaoAtual();

        if (posicao == null) {
            return;
        }

        Casa casaDestino = posicao.getCasa();

        processador.processar(jogador, casaDestino);

        String efeito = processador.getUltimoEfeito();

        String registro = "Rodada " + rodada
                + " | Jogador: " + jogador.getNome()
                + " | Dados: " + resultadoDados
                + " | Destino: " + casaDestino.getNome()
                + " | Efeito: " + efeito;

        historico.adicionar(registro);

        System.out.println("\nFim da rodada de " + jogador.getNome());
        System.out.println("Saldo atual: R$ " + jogador.getSaldo());
    }

    public void executarNaRodada(Jogador jogador, int numeroRodada) {
        int resultadoDados = dados.lancar();
        executar(jogador, resultadoDados, numeroRodada);
    }


    public void executar(Jogador jogador) {

        int resultadoDados = dados.lancar();

        executar(jogador, resultadoDados);
    }

    public void exibirHistorico() {
        historico.exibirHistorico();
    }
}

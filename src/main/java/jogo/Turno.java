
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
        this.processador.definirClubes(tabuleiro.getClubes());
        this.processador.definirClubes(tabuleiro.getClubes());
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
        executarComDados(jogador, resultadoDados, 0, numeroRodada);
    }

    private void executarComDados(Jogador jogador, int dado1, int dado2, int numeroRodada) {
        if (jogador == null || jogador.isEliminado()) return;
        int resultadoDados = dado1 + dado2;
        if (resultadoDados < 2 || resultadoDados > 12) {
            System.out.println("Resultado dos dados invalido.");
            return;
        }

        rodada = numeroRodada;
        System.out.println("\n===== RODADA " + rodada + " =====");
        System.out.println("Vez de: " + jogador.getNome());
        System.out.println("Resultado dos dados: " + resultadoDados);

        if (jogador.isNaSerieB()) {
            if (dado1 > 0 && dado1 == dado2) {
                jogador.retornarSerieA();
                System.out.println(jogador.getNome() + " tirou dados iguais e voltou para a Serie A!");
            } else {
                jogador.registrarTentativaSerieB();
                System.out.println("Tentativa na Serie B: " + jogador.getTentativasSerieB() + "/3");
                if (jogador.getTentativasSerieB() >= 3) {
                    jogador.retornarSerieA();
                    System.out.println(jogador.getNome() + " foi liberado e voltara a jogar normalmente na proxima rodada.");
                }
                historico.adicionar("Rodada " + rodada + " | " + jogador.getNome()
                        + " | Tentativa na Serie B | Dados: " + resultadoDados);
                return;
            }
        }

        movimentacao.avancar(jogador, resultadoDados);
        No posicao = jogador.getPosicaoAtual();
        if (posicao == null) return;

        Casa casaDestino = posicao.getCasa();
        processador.processar(jogador, casaDestino);
        String efeito = processador.getUltimoEfeito();
        historico.adicionar("Rodada " + rodada + " | Jogador: " + jogador.getNome()
                + " | Dados: " + resultadoDados + " | Destino: " + casaDestino.getNome()
                + " | Efeito: " + efeito);

        System.out.println("\nFim da rodada de " + jogador.getNome());
        System.out.println("Saldo atual: R$ " + jogador.getSaldo());
    }

    public void executarNaRodada(Jogador jogador, int numeroRodada) {
        int[] resultado = dados.lancarDados();
        executarComDados(jogador, resultado[0], resultado[1], numeroRodada);
    }

    public void executar(Jogador jogador) {
        int[] resultado = dados.lancarDados();
        executarComDados(jogador, resultado[0], resultado[1], rodada + 1);
    }

    public void exibirHistorico() {
        historico.exibirHistorico();
    }
}

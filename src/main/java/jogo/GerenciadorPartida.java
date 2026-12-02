
package jogo;

import estruturas.FilaJogadores;
import estruturas.FilaRebaixados;
import modelo.Jogador;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorPartida {

    private FilaJogadores filaJogadores;
    private FilaRebaixados filaRebaixados;
    private Turno turno;
    private List<Jogador> todosJogadores;

    public GerenciadorPartida(Tabuleiro tabuleiro) {
        this(tabuleiro, new ConfiguracaoJogo());
    }

    public GerenciadorPartida(Tabuleiro tabuleiro, ConfiguracaoJogo configuracao) {
        this.filaJogadores = new FilaJogadores();
        this.filaRebaixados = new FilaRebaixados();
        this.turno = new Turno(tabuleiro, configuracao);
        this.todosJogadores = new ArrayList<>();
    }

    public void adicionarJogador(Jogador jogador) {

        if (jogador == null || jogador.isEliminado()) {
            return;
        }

        if (todosJogadores.contains(jogador)) {
            return;
        }

        todosJogadores.add(jogador);
        filaJogadores.adicionar(jogador);
        turno.definirJogadoresParticipantes(todosJogadores);
    }

    private Jogador retirarProximoJogador() {

        while (!filaJogadores.estaVazia()) {

            Jogador jogador = filaJogadores.remover();

            if (jogador != null && !jogador.isEliminado()) {
                return jogador;
            }
        }

        return null;
    }

    public void executarProximoTurno() {

        Jogador jogador = retirarProximoJogador();

        if (jogador == null) {
            return;
        }

        turno.executar(jogador);
        atualizarFilaRebaixados(jogador);

        if (!jogador.isEliminado()) {
            filaJogadores.adicionar(jogador);
        }
    }

    public void executarProximoTurno(int resultadoDados) {

        Jogador jogador = retirarProximoJogador();

        if (jogador == null) {
            return;
        }

        turno.executar(jogador, resultadoDados);
        atualizarFilaRebaixados(jogador);

        if (!jogador.isEliminado()) {
            filaJogadores.adicionar(jogador);
        }
    }

    public void executarRodada() {

        int quantidade = filaJogadores.getQuantidade();

        for (int i = 0; i < quantidade; i++) {

            if (getQuantidadeJogadoresAtivos() <= 1) {
                break;
            }

            executarProximoTurno();
        }
    }

    public void executarRodada(int resultadoDados) {

        int quantidade = filaJogadores.getQuantidade();

        for (int i = 0; i < quantidade; i++) {

            if (getQuantidadeJogadoresAtivos() <= 1) {
                break;
            }

            executarProximoTurno(resultadoDados);
        }
    }

    public void executarRodadaOficial(int numeroRodada) {

        int quantidade = filaJogadores.getQuantidade();

        for (int i = 0; i < quantidade; i++) {

            if (getQuantidadeJogadoresAtivos() <= 1) {
                break;
            }

            Jogador jogador = retirarProximoJogador();

            if (jogador == null) {
                break;
            }

            turno.executarNaRodada(jogador, numeroRodada);
            atualizarFilaRebaixados(jogador);

            if (!jogador.isEliminado()) {
                filaJogadores.adicionar(jogador);
            }
        }
    }

    public void executarRodadaOficial(int numeroRodada, int resultadoDados) {

        int quantidade = filaJogadores.getQuantidade();

        for (int i = 0; i < quantidade; i++) {

            if (getQuantidadeJogadoresAtivos() <= 1) {
                break;
            }

            Jogador jogador = retirarProximoJogador();

            if (jogador == null) {
                break;
            }

            turno.executar(jogador, resultadoDados, numeroRodada);
            atualizarFilaRebaixados(jogador);

            if (!jogador.isEliminado()) {
                filaJogadores.adicionar(jogador);
            }
        }
    }

    private void atualizarFilaRebaixados(Jogador jogador) {
        if (jogador.isNaSerieB() && !jogador.isEliminado()) filaRebaixados.adicionar(jogador);
        else filaRebaixados.remover(jogador);
    }

    public void exibirFilaRebaixados() {
        filaRebaixados.exibirFila();
    }

    public int getQuantidadeJogadoresAtivos() {
        return filaJogadores.contarJogadoresAtivos();
    }

    public List<Jogador> getTodosJogadores() {
        return todosJogadores;
    }

    public void exibirFila() {
        filaJogadores.exibirFila();
    }

    public void exibirHistorico() {
        turno.exibirHistorico();
    }
}

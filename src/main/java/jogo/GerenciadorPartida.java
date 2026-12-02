
package jogo;

import estruturas.FilaJogadores;
import modelo.Jogador;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorPartida {

    private FilaJogadores filaJogadores;
    private Turno turno;
    private List<Jogador> todosJogadores;

    public GerenciadorPartida(Tabuleiro tabuleiro) {
        this(tabuleiro, new ConfiguracaoJogo());
    }

    public GerenciadorPartida(Tabuleiro tabuleiro, ConfiguracaoJogo configuracao) {
        this.filaJogadores = new FilaJogadores();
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

            if (!jogador.isEliminado()) {
                filaJogadores.adicionar(jogador);
            }
        }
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

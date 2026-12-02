
import jogo.ControlePartida;
import jogo.Tabuleiro;
import modelo.Jogador;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("          FUTEBOL MANAGER");
        System.out.println("======================================");

        // Criar o tabuleiro
        Tabuleiro tabuleiro = new Tabuleiro();

        // Criar o controle da partida
        ControlePartida controle = new ControlePartida(tabuleiro);

        // Cadastrar jogadores
        Jogador pedro = new Jogador("Pedro");
        Jogador maria = new Jogador("Maria");
        Jogador joao = new Jogador("Joao");

        controle.adicionarJogador(pedro);
        controle.adicionarJogador(maria);
        controle.adicionarJogador(joao);

        // Exibir tabuleiro
        System.out.println("\n===== TABULEIRO =====");
        tabuleiro.exibirTabuleiro();

        // Iniciar partida com dados aleatórios
        System.out.println("\n===== INICIANDO PARTIDA =====");
        controle.iniciar();
    }
}

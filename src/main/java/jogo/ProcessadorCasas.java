
package jogo;

import modelo.Casa;
import modelo.Carta;
import modelo.Clube;
import modelo.Jogador;
import servicos.RegrasFinanceiras;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ProcessadorCasas {

    private RegrasFinanceiras regrasFinanceiras;
    private Baralho baralho;
    private Movimentacao movimentacao;

    private String ultimoEfeito;
    private List<Jogador> jogadoresParticipantes = new ArrayList<>();
    private List<Clube> clubesDoTabuleiro = new ArrayList<>();

    private static final Scanner scanner = EntradaConsole.SCANNER;

    public ProcessadorCasas(Movimentacao movimentacao) {
        this.regrasFinanceiras = new RegrasFinanceiras();
        this.baralho = new Baralho();
        this.movimentacao = movimentacao;
        this.ultimoEfeito = "";
    }

    public ProcessadorCasas(Movimentacao movimentacao, Baralho baralho) {
        this.regrasFinanceiras = new RegrasFinanceiras();
        this.movimentacao = movimentacao;
        this.baralho = baralho;
        this.ultimoEfeito = "";
    }

    public void definirClubes(List<Clube> clubes) {
        clubesDoTabuleiro = clubes == null ? new ArrayList<>() : clubes;
    }

    public void definirJogadoresParticipantes(List<Jogador> jogadores) {
        jogadoresParticipantes = jogadores == null
                ? new ArrayList<>() : jogadores;
    }

    public String getUltimoEfeito() {
        return ultimoEfeito;
    }

    public void processar(Jogador jogador, Casa casa) {
        ultimoEfeito = "";
        processar(jogador, casa, true);
    }

    private void processar(
            Jogador jogador,
            Casa casa,
            boolean permitirCarta) {

        if (jogador == null || casa == null || jogador.isEliminado()) {
            return;
        }

        switch (casa.getTipo()) {

            case INICIO:
                System.out.println("Voce esta na casa Inicio!");
                ultimoEfeito = "Passou pela casa Inicio";
                break;

            case SORTE:
            case AZAR:

                if (permitirCarta) {
                    processarCarta(jogador);
                } else {
                    System.out.println(
                            "Destino de carta: nenhuma segunda carta sera comprada."
                    );
                    ultimoEfeito = "Chegou em " + casa.getNome();
                }

                break;

            case FOLHA_PAGAMENTO:
                regrasFinanceiras.cobrarFolhaPagamento(jogador);
                ultimoEfeito = "Pagou a folha de pagamento";
                break;

            case SERIE_B:
                jogador.rebaixar();
                ultimoEfeito = "Foi rebaixado para a Serie B";
                System.out.println(jogador.getNome() + " foi rebaixado para a Serie B.");
                break;

            case LEILAO:
                realizarLeilao(jogador);
                break;

            case PREMIO_TITULO:
                regrasFinanceiras.receberPremioTitulo(jogador);
                ultimoEfeito = "Recebeu o premio por titulos";
                break;

            case CLUBE:
                processarCasaClube(jogador, casa.getClube());
                break;
        }
    }

    private void processarCasaClube(Jogador jogador, Clube clube) {

        if (clube == null) {
            ultimoEfeito = "Casa de clube sem clube associado";
            return;
        }

        if (clube.estaDisponivel()) {

            System.out.println("\n=== CLUBE DISPONIVEL ===");
            System.out.println("Clube: " + clube.getNome());
            System.out.println("Valor: R$ " + clube.getValorOriginal());
            System.out.println("Seu saldo: R$ " + jogador.getSaldo());

            if (jogador.getSaldo() < clube.getValorOriginal()) {
                System.out.println(
                        "Saldo insuficiente para comprar este clube!"
                );
                ultimoEfeito = "Nao conseguiu comprar " + clube.getNome()
                        + " por falta de saldo";
                clube.aumentarMultiplicador();
                return;
            }

            System.out.println("\nDeseja comprar este clube?");
            System.out.println("1 - Sim");
            System.out.println("2 - Nao");
            System.out.print("Escolha: ");

            int escolha;

            try {
                escolha = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opcao invalida. Compra cancelada.");
                ultimoEfeito = "Compra de " + clube.getNome()
                        + " cancelada por opcao invalida";
                clube.aumentarMultiplicador();
                return;
            }

            if (escolha == 1) {

                regrasFinanceiras.comprarClube(jogador, clube);

                if (clube.getProprietario() == jogador) {
                    ultimoEfeito = "Comprou o clube " + clube.getNome();
                } else {
                    ultimoEfeito = "Nao conseguiu comprar " + clube.getNome();
                }

            } else if (escolha == 2) {

                System.out.println("Voce decidiu nao comprar o clube.");
                ultimoEfeito = "Recusou a compra de " + clube.getNome();
                clube.aumentarMultiplicador();

            } else {

                System.out.println("Opcao invalida. Compra cancelada.");
                ultimoEfeito = "Compra de " + clube.getNome()
                        + " cancelada por opcao invalida";
            }

        } else if (clube.getProprietario() == jogador) {

            System.out.println(
                    "Voce ja e dono do clube " + clube.getNome()
            );

            ultimoEfeito = "Visitou seu proprio clube: " + clube.getNome();

        } else {

            System.out.println(
                    "\nVoce visitou o clube " + clube.getNome()
            );

            regrasFinanceiras.cobrarTaxaMando(jogador, clube);

            ultimoEfeito = "Visitou " + clube.getNome()
                    + " e teve a taxa de mando processada";
        }
    }

    /**
     * Leiloa um clube sem proprietario. Cada participante oferece uma vez
     * ou passa; a ordem comeca no proximo jogador e termina com o atual.
     */
    private void realizarLeilao(Jogador jogadorDaVez) {
        List<Clube> disponiveis = new ArrayList<>();
        for (Clube clube : clubesDoTabuleiro) {
            if (clube.estaDisponivel()) disponiveis.add(clube);
        }
        if (disponiveis.isEmpty()) {
            System.out.println("Nao ha clubes disponiveis para leilao.");
            ultimoEfeito = "Leilao sem clubes disponiveis";
            return;
        }
        if (jogadoresParticipantes.isEmpty()
                || !jogadoresParticipantes.contains(jogadorDaVez)) {
            System.out.println("Leilao indisponivel: participantes nao cadastrados.");
            ultimoEfeito = "Leilao sem participantes";
            return;
        }

        Clube clube = disponiveis.get(new Random().nextInt(disponiveis.size()));
        double lanceMinimo = clube.getValorOriginal() * 0.50;
        double maiorLance = 0;
        Jogador vencedor = null;

        System.out.println("\n=== LEILAO DE CLUBES ===");
        System.out.println("Clube sorteado: " + clube.getNome());
        System.out.printf("Lance minimo: R$ %.2f%n", lanceMinimo);

        int indiceAtual = jogadoresParticipantes.indexOf(jogadorDaVez);
        for (int passo = 1; passo <= jogadoresParticipantes.size(); passo++) {
            int indice = (indiceAtual + passo) % jogadoresParticipantes.size();
            Jogador participante = jogadoresParticipantes.get(indice);
            if (participante == null || participante.isEliminado()) continue;

            System.out.println("\nVez de ofertar: " + participante.getNome());
            System.out.println("Maior lance atual: R$ " + maiorLance);
            System.out.print("Informe seu lance ou 0 para passar: ");
            double oferta;
            try {
                oferta = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                oferta = 0;
            }

            if (oferta == 0) {
                System.out.println("Jogador passou.");
            } else if (oferta >= lanceMinimo && oferta > maiorLance
                    && oferta <= participante.getSaldo()) {
                maiorLance = oferta;
                vencedor = participante;
                System.out.println("Oferta registrada.");
            } else {
                System.out.println("Oferta invalida. Considerada como passe.");
            }
        }

        if (vencedor != null && regrasFinanceiras.comprarClubeEmLeilao(vencedor, clube, maiorLance)) {
            ultimoEfeito = "Leilao: " + vencedor.getNome() + " comprou " + clube.getNome()
                    + " por R$ " + maiorLance;
        } else {
            ultimoEfeito = "Leilao encerrado sem ofertas validas";
            System.out.println("Sem ofertas validas. O clube continua disponivel.");
        }
    }

    private void processarCarta(Jogador jogador) {

        Carta carta = baralho.comprarCarta();

        if (carta == null) {
            System.out.println("Nao ha cartas disponiveis.");
            ultimoEfeito = "Nao havia cartas disponiveis";
            return;
        }

        System.out.println("\n=== CARTA SORTEADA ===");
        System.out.println(carta.getDescricao());

        switch (carta.getTipo()) {

            case AVANCAR:

                movimentacao.avancar(
                        jogador,
                        carta.getQuantidade()
                );

                processarDestinoDaCarta(jogador);

                ultimoEfeito = carta.getDescricao()
                        + " | " + ultimoEfeito;
                break;

            case RETROCEDER:

                movimentacao.retroceder(
                        jogador,
                        carta.getQuantidade()
                );

                processarDestinoDaCarta(jogador);

                ultimoEfeito = carta.getDescricao()
                        + " | " + ultimoEfeito;
                break;

            case GANHAR_DINHEIRO:

                jogador.adicionarSaldo(carta.getQuantidade());

                System.out.println(
                        "Voce recebeu R$ " + carta.getQuantidade()
                );

                ultimoEfeito = carta.getDescricao();
                break;

            case PERDER_DINHEIRO:

                regrasFinanceiras.realizarPagamento(
                        jogador,
                        null,
                        carta.getQuantidade()
                );

                System.out.println(
                        "Voce perdeu R$ " + carta.getQuantidade()
                );

                ultimoEfeito = carta.getDescricao();
                break;

            case REBAIXAR:
                jogador.rebaixar();
                System.out.println(jogador.getNome() + " foi rebaixado para a Serie B pela carta.");
                ultimoEfeito = carta.getDescricao();
                break;
        }

        baralho.descartarCarta(carta);
    }

    private void processarDestinoDaCarta(Jogador jogador) {

        if (jogador.isEliminado()
                || jogador.getPosicaoAtual() == null) {
            return;
        }

        Casa destino = jogador.getPosicaoAtual().getCasa();

        System.out.println("\n=== EFEITO DO DESTINO ===");
        System.out.println("Voce chegou em: " + destino.getNome());

        processar(jogador, destino, false);
    }
}

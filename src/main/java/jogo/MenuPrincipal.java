package jogo;

import modelo.Jogador;
import modelo.Clube;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Menu de configuracao e inicializacao da partida.
 * Os jogadores sao cadastrados antes do inicio para preservar a ordem da fila.
 */
public class MenuPrincipal {

    private static final int MIN_JOGADORES = 2;
    private static final int MAX_JOGADORES = 6;

    private final Scanner scanner;
    private final List<Jogador> jogadores;
    private final Tabuleiro tabuleiro;
    private final ConfiguracaoJogo configuracao;

    public MenuPrincipal() {
        this.scanner = EntradaConsole.SCANNER;
        this.jogadores = new ArrayList<>();
        this.tabuleiro = new Tabuleiro();
        this.configuracao = new ConfiguracaoJogo();
    }

    public void executar() {
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarJogador();
                    break;
                case 2:
                    listarJogadores();
                    break;
                case 3:
                    editarJogador();
                    break;
                case 4:
                    removerJogador();
                    break;
                case 5:
                    tabuleiro.exibirTabuleiro();
                    break;
                case 6:
                    gerenciarClubes();
                    break;
                case 7:
                    configurarPartida();
                    break;
                case 8:
                    iniciarPartida();
                    break;
                case 9:
                    carregarDadosDeTeste();
                    break;
                case 0:
                    System.out.println("Encerrando o Futebol Manager.");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n======================================");
        System.out.println("           FUTEBOL MANAGER");
        System.out.println("Ulisses Fernandes Guimaraes & Leonardo Borba");
        System.out.println("======================================");
        System.out.println("Jogadores cadastrados: " + jogadores.size()
                + "/" + MAX_JOGADORES);
        System.out.println("1 - Cadastrar jogador");
        System.out.println("2 - Listar jogadores");
        System.out.println("3 - Alterar nome de jogador");
        System.out.println("4 - Remover jogador");
        System.out.println("5 - Exibir tabuleiro e clubes");
        System.out.println("6 - Gerenciar clubes");
        System.out.println("7 - Configurar partida");
        System.out.println("8 - Iniciar partida");
        System.out.println("9 - Carregar dados pre-cadastrados de teste");
        System.out.println("0 - Sair");
        System.out.println("======================================");
    }

    private void cadastrarJogador() {
        if (jogadores.size() >= MAX_JOGADORES) {
            System.out.println("Limite de seis jogadores atingido.");
            return;
        }

        System.out.print("Nome do jogador: ");
        String nome = scanner.nextLine().trim();

        if (nome.isEmpty()) {
            System.out.println("O nome nao pode ficar vazio.");
            return;
        }

        if (buscarJogador(nome) != null) {
            System.out.println("Ja existe um jogador com esse nome.");
            return;
        }

        jogadores.add(new Jogador(nome, configuracao.getSaldoInicial()));
        System.out.println("Jogador cadastrado com saldo inicial de R$ " + configuracao.getSaldoInicial() + ".");
    }

    private void listarJogadores() {
        System.out.println("\n===== JOGADORES CADASTRADOS =====");
        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }

        for (int i = 0; i < jogadores.size(); i++) {
            Jogador jogador = jogadores.get(i);
            System.out.println((i + 1) + " - " + jogador.getNome()
                    + " | Saldo: R$ " + String.format("%.2f", jogador.getSaldo()));
        }
    }

    private void editarJogador() {
        if (jogadores.isEmpty()) {
            System.out.println("Cadastre um jogador primeiro.");
            return;
        }

        listarJogadores();
        System.out.print("Nome atual do jogador: ");
        String atual = scanner.nextLine().trim();
        Jogador jogador = buscarJogador(atual);

        if (jogador == null) {
            System.out.println("Jogador nao encontrado.");
            return;
        }

        System.out.print("Novo nome: ");
        String novoNome = scanner.nextLine().trim();

        if (novoNome.isEmpty()) {
            System.out.println("O nome nao pode ficar vazio.");
            return;
        }

        Jogador existente = buscarJogador(novoNome);
        if (existente != null && existente != jogador) {
            System.out.println("Ja existe outro jogador com esse nome.");
            return;
        }

        jogador.setNome(novoNome);
        System.out.println("Cadastro atualizado.");
    }

    private void removerJogador() {
        if (jogadores.isEmpty()) {
            System.out.println("Nao ha jogadores cadastrados.");
            return;
        }

        listarJogadores();
        System.out.print("Nome do jogador que deseja remover: ");
        String nome = scanner.nextLine().trim();
        Jogador jogador = buscarJogador(nome);

        if (jogador == null) {
            System.out.println("Jogador nao encontrado.");
            return;
        }

        jogadores.remove(jogador);
        System.out.println("Jogador removido.");
    }

    private Jogador buscarJogador(String nome) {
        for (Jogador jogador : jogadores) {
            if (jogador.getNome().equalsIgnoreCase(nome)) {
                return jogador;
            }
        }
        return null;
    }

    private void gerenciarClubes() {
        int opcao;
        do {
            System.out.println("\n===== CADASTRO DE CLUBES =====");
            System.out.println("Clubes cadastrados: " + tabuleiro.getClubes().size() + "/40");
            System.out.println("1 - Listar clubes");
            System.out.println("2 - Cadastrar clube");
            System.out.println("3 - Alterar clube");
            System.out.println("4 - Remover clube");
            System.out.println("0 - Voltar");
            opcao = lerInteiro("Opcao: ");
            switch (opcao) {
                case 1:
                    for (Clube c : tabuleiro.getClubes()) {
                        System.out.println(c.getNome() + " | Valor: R$ " + c.getValorOriginal()
                                + " | Taxa: R$ " + c.getTaxaMandoBase());
                    }
                    break;
                case 2:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine().trim();
                    double valor = lerDouble("Valor de aquisicao: ");
                    double taxa = lerDouble("Taxa de mando: ");
                    if (tabuleiro.cadastrarClube(new Clube(nome, valor, taxa)))
                        System.out.println("Clube cadastrado.");
                    else System.out.println("Cadastro recusado: confira nome unico e limite de 40 clubes.");
                    break;
                case 3:
                    System.out.print("Nome atual: ");
                    String atual = scanner.nextLine().trim();
                    System.out.print("Novo nome: ");
                    String novo = scanner.nextLine().trim();
                    double novoValor = lerDouble("Novo valor: ");
                    double novaTaxa = lerDouble("Nova taxa: ");
                    if (tabuleiro.editarClube(atual, novo, novoValor, novaTaxa))
                        System.out.println("Clube atualizado.");
                    else System.out.println("Nao foi possivel atualizar o clube.");
                    break;
                case 4:
                    System.out.print("Nome do clube: ");
                    String remover = scanner.nextLine().trim();
                    if (tabuleiro.removerClube(remover))
                        System.out.println("Clube removido.");
                    else System.out.println("Remocao recusada: minimo de 10 clubes ou clube inexistente/em posse.");
                    break;
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private double lerDouble(String mensagem) {
        System.out.print(mensagem);
        try {
            double valor = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            if (valor <= 0) return -1;
            return valor;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void configurarPartida() {
        System.out.println("\n===== CONFIGURACOES DA PARTIDA =====");
        System.out.println("Saldo inicial atual: R$ " + configuracao.getSaldoInicial());
        System.out.println("Patrocinio por volta atual: R$ " + configuracao.getPatrocinioPorVolta());
        System.out.println("Limite de rodadas atual: " + configuracao.getLimiteRodadas());
        System.out.println("Quantidade de historico atual: " + configuracao.getLimiteHistorico());
        System.out.println("Semente aleatoria: " + (configuracao.possuiSementeConfigurada() ? configuracao.getSementeAleatoria() : "aleatoria"));
        System.out.println("1 - Alterar saldo inicial");
        System.out.println("2 - Alterar patrocinio por volta");
        System.out.println("3 - Alterar limite de rodadas");
        System.out.println("4 - Alterar limite do historico");
        System.out.println("5 - Definir semente para testes");
        System.out.println("6 - Remover semente (modo aleatorio)");
        System.out.println("0 - Voltar");
        int opcao = lerInteiro("Opcao: ");
        boolean alterado;
        switch (opcao) {
            case 1:
                alterado = configuracao.setSaldoInicial(lerDouble("Novo saldo inicial: "));
                break;
            case 2:
                alterado = configuracao.setPatrocinioPorVolta(lerDouble("Novo patrocinio: "));
                break;
            case 3:
                alterado = configuracao.setLimiteRodadas(lerInteiro("Novo limite de rodadas: "));
                break;
            case 4:
                alterado = configuracao.setLimiteHistorico(lerInteiro("Novo limite de registros: "));
                break;
            case 5:
                configuracao.setSementeAleatoria(lerLong("Semente numerica: "));
                alterado = true;
                break;
            case 6:
                configuracao.limparSementeAleatoria();
                alterado = true;
                break;
            case 0:
                return;
            default:
                System.out.println("Opcao invalida.");
                return;
        }
        System.out.println(alterado ? "Configuracao atualizada. O novo saldo vale para os proximos jogadores cadastrados." : "Valor invalido. Configuracao anterior mantida.");
    }

    private void carregarDadosDeTeste() {
        if (buscarJogador("Ulisses Fernandes Guimaraes") == null && jogadores.size() < MAX_JOGADORES) {
            jogadores.add(new Jogador("Ulisses Fernandes Guimaraes", configuracao.getSaldoInicial()));
        }
        if (buscarJogador("Leonardo Borba") == null && jogadores.size() < MAX_JOGADORES) {
            jogadores.add(new Jogador("Leonardo Borba", configuracao.getSaldoInicial()));
        }

        if (tabuleiro.buscarClube("Clube Teste Azul") == null && tabuleiro.getClubes().size() < 40) {
            tabuleiro.cadastrarClube(new Clube("Clube Teste Azul", 200000, 20000));
        }
        if (tabuleiro.buscarClube("Clube Teste Vermelho") == null && tabuleiro.getClubes().size() < 40) {
            tabuleiro.cadastrarClube(new Clube("Clube Teste Vermelho", 250000, 25000));
        }

        System.out.println("Dados de teste carregados (quando havia espaco disponivel).");
        listarJogadores();
    }

    private void iniciarPartida() {
        if (jogadores.size() < MIN_JOGADORES) {
            System.out.println("Cadastre pelo menos dois jogadores para iniciar.");
            return;
        }

        System.out.println("\n===== CONFIRMACAO DA PARTIDA =====");
        System.out.println("Jogadores: " + jogadores.size());
        System.out.println("Saldo inicial: R$ " + configuracao.getSaldoInicial());
        System.out.println("Patrocinio por volta: R$ " + configuracao.getPatrocinioPorVolta());
        System.out.println("Limite: " + configuracao.getLimiteRodadas() + " rodadas");
        System.out.print("Deseja iniciar? (S/N): ");

        String confirmacao = scanner.nextLine().trim();
        if (!confirmacao.equalsIgnoreCase("S")) {
            System.out.println("Partida nao iniciada.");
            return;
        }

        ControlePartida controle = new ControlePartida(tabuleiro, configuracao);
        for (Jogador jogador : jogadores) {
            controle.adicionarJogador(jogador);
        }

        System.out.println("\n===== INICIANDO PARTIDA =====");
        controle.iniciar();
        System.out.println("\nPartida encerrada. Voltando ao menu.");
    }

    private long lerLong(String mensagem) {
        System.out.print(mensagem);
        try { return Long.parseLong(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { return System.nanoTime(); }
    }

    private int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        String entrada = scanner.nextLine().trim();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

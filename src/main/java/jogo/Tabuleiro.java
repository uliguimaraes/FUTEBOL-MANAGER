
package jogo;

import modelo.Casa;
import modelo.Clube;
import estruturas.ListaCircularDuplamenteLigada;

import java.util.ArrayList;
import java.util.List;

public class Tabuleiro {

    private ListaCircularDuplamenteLigada lista;
    private List<Clube> clubes;

    public Tabuleiro() {
        this.lista = new ListaCircularDuplamenteLigada();
        this.clubes = criarClubes();

        montarTabuleiro();
    }

    // Cadastra os 20 clubes da Serie A de 2026
    private List<Clube> criarClubes() {

        List<Clube> listaClubes = new ArrayList<>();

        listaClubes.add(new Clube("Athletico-PR", 520000, 52000));
        listaClubes.add(new Clube("Atletico-MG", 550000, 55000));
        listaClubes.add(new Clube("Bahia", 280000, 28000));
        listaClubes.add(new Clube("Botafogo", 450000, 45000));
        listaClubes.add(new Clube("Chapecoense", 180000, 18000));
        listaClubes.add(new Clube("Corinthians", 850000, 85000));
        listaClubes.add(new Clube("Coritiba", 250000, 25000));
        listaClubes.add(new Clube("Cruzeiro", 500000, 50000));
        listaClubes.add(new Clube("Flamengo", 1000000, 100000));
        listaClubes.add(new Clube("Fluminense", 400000, 40000));
        listaClubes.add(new Clube("Gremio", 600000, 60000));
        listaClubes.add(new Clube("Internacional", 650000, 65000));
        listaClubes.add(new Clube("Mirassol", 300000, 30000));
        listaClubes.add(new Clube("Palmeiras", 950000, 95000));
        listaClubes.add(new Clube("Red Bull Bragantino", 480000, 48000));
        listaClubes.add(new Clube("Remo", 170000, 17000));
        listaClubes.add(new Clube("Santos", 200000, 20000));
        listaClubes.add(new Clube("Sao Paulo", 900000, 90000));
        listaClubes.add(new Clube("Vasco", 350000, 35000));
        listaClubes.add(new Clube("Vitoria", 260000, 26000));

        return listaClubes;
    }

    // Monta o tabuleiro distribuindo as casas especiais e os clubes
    private void montarTabuleiro() {

        int quantidadeEspeciais = 6;
        int totalCasas = clubes.size() + quantidadeEspeciais;

        Casa[] casas = new Casa[totalCasas];

        Casa[] especiais = {
                new Casa(Casa.Tipo.INICIO, "Inicio"),
                new Casa(Casa.Tipo.SORTE, "Sorte ou Azar"),
                new Casa(Casa.Tipo.FOLHA_PAGAMENTO, "Folha de Pagamento"),
                new Casa(Casa.Tipo.SERIE_B, "Serie B"),
                new Casa(Casa.Tipo.LEILAO, "Leilao de Clubes"),
                new Casa(Casa.Tipo.PREMIO_TITULO, "Premio do Titulo")
        };

        // Distribui as casas especiais usando a formula do enunciado
        for (int k = 0; k < quantidadeEspeciais; k++) {

            int posicao = (int) Math.round(
                    (double) k * totalCasas / quantidadeEspeciais
            );

            casas[posicao] = especiais[k];
        }

        // Preenche as posicoes restantes com os clubes
        int indiceClube = 0;

        for (int i = 0; i < totalCasas; i++) {

            if (casas[i] == null) {
                casas[i] = new Casa(clubes.get(indiceClube));
                indiceClube++;
            }
        }

        // Insere todas as casas na lista circular
        for (int i = 0; i < totalCasas; i++) {
            lista.adicionar(casas[i]);
        }
    }

    public ListaCircularDuplamenteLigada getLista() {
        return lista;
    }

    public List<Clube> getClubes() {
        return clubes;
    }

    public boolean cadastrarClube(Clube clube) {
        if (clube == null || clube.getNome() == null || clube.getNome().trim().isEmpty()
                || clube.getValorOriginal() <= 0 || clube.getTaxaMandoBase() <= 0
                || clubes.size() >= 40 || buscarClube(clube.getNome()) != null) {
            return false;
        }
        clubes.add(clube);
        reconstruirTabuleiro();
        return true;
    }

    public boolean removerClube(String nome) {
        Clube clube = buscarClube(nome);
        if (clube == null || clubes.size() <= 10 || clube.getProprietario() != null) {
            return false;
        }
        clubes.remove(clube);
        reconstruirTabuleiro();
        return true;
    }

    public boolean editarClube(String nomeAtual, String novoNome, double valor, double taxa) {
        Clube clube = buscarClube(nomeAtual);
        if (clube == null || novoNome == null || novoNome.trim().isEmpty()
                || valor <= 0 || taxa <= 0) return false;
        Clube duplicado = buscarClube(novoNome);
        if (duplicado != null && duplicado != clube) return false;
        clube.setNome(novoNome.trim());
        clube.setValorOriginal(valor);
        clube.setTaxaMandoBase(taxa);
        reconstruirTabuleiro();
        return true;
    }

    public Clube buscarClube(String nome) {
        if (nome == null) return null;
        for (Clube clube : clubes) {
            if (clube.getNome().equalsIgnoreCase(nome.trim())) return clube;
        }
        return null;
    }

    private void reconstruirTabuleiro() {
        lista = new ListaCircularDuplamenteLigada();
        montarTabuleiro();
    }

    public void exibirTabuleiro() {
        System.out.println("===== FUTEBOL MANAGER =====");

        lista.exibirFrente();

        System.out.println("===========================");
        System.out.println("Total de casas: " + lista.getTamanho());
    }
}

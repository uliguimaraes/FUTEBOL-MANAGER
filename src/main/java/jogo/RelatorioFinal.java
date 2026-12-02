
package jogo;

import modelo.Clube;
import modelo.Jogador;

import java.util.ArrayList;
import java.util.List;

public class RelatorioFinal {

    public void gerar(List<Jogador> jogadores, List<Clube> clubes) {

        if (jogadores == null || jogadores.isEmpty()) {
            System.out.println("Nenhum jogador para gerar o relatorio.");
            return;
        }

        List<Jogador> classificacao = new ArrayList<>(jogadores);

        ordenarPorPatrimonio(classificacao);

        System.out.println("\n========================================");
        System.out.println("          RELATORIO FINAL");
        System.out.println("========================================");

        for (int i = 0; i < classificacao.size(); i++) {

            Jogador jogador = classificacao.get(i);

            double valorClubes = calcularValorClubes(jogador);
            double patrimonio = calcularPatrimonio(jogador);

            System.out.println("\n" + (i + 1) + "º LUGAR");
            System.out.println("Jogador: " + jogador.getNome());

            System.out.printf("Saldo: R$ %.2f%n", jogador.getSaldo());

            System.out.println("Temporadas completas: "
                    + jogador.getTemporadasCompletas());

            System.out.println("Quantidade de clubes: "
                    + jogador.getClubes().size());

            System.out.printf("Valor dos clubes: R$ %.2f%n", valorClubes);
            System.out.printf("Patrimonio total: R$ %.2f%n", patrimonio);

            System.out.printf("Taxas de mando pagas: R$ %.2f%n",
                    jogador.getTotalPagoTaxas());

            System.out.printf("Taxas de mando recebidas: R$ %.2f%n",
                    jogador.getTotalRecebidoTaxas());

            System.out.println("Total de rebaixamentos: "
                    + jogador.getTotalRebaixamentos());

            String situacao = jogador.isEliminado() ? "Eliminado"
                    : jogador.isNaSerieB() ? "Na Serie B" : "Ativo na Serie A";
            System.out.println("Situacao: " + situacao);
        }

        exibirMaiorReceita(classificacao);
        exibirMaiorTaxaCobrada(clubes);
        exibirResultadoFinal(classificacao);
    }

    private double calcularValorClubes(Jogador jogador) {

        double total = 0.0;

        for (Clube clube : jogador.getClubes()) {
            total += clube.getValorOriginal();
        }

        return total;
    }

    private double calcularPatrimonio(Jogador jogador) {
        return jogador.getSaldo() + calcularValorClubes(jogador);
    }

    private void ordenarPorPatrimonio(List<Jogador> jogadores) {

        for (int i = 0; i < jogadores.size() - 1; i++) {

            int melhorPosicao = i;

            for (int j = i + 1; j < jogadores.size(); j++) {

                Jogador atual = jogadores.get(j);
                Jogador melhor = jogadores.get(melhorPosicao);

                double patrimonioAtual = calcularPatrimonio(atual);
                double patrimonioMelhor = calcularPatrimonio(melhor);

                int statusAtual = prioridadeStatus(atual);
                int statusMelhor = prioridadeStatus(melhor);

                if (statusAtual > statusMelhor
                        || (statusAtual == statusMelhor
                        && (patrimonioAtual > patrimonioMelhor
                        || (patrimonioAtual == patrimonioMelhor
                        && atual.getSaldo() > melhor.getSaldo())))) {

                    melhorPosicao = j;
                }
            }

            Jogador temporario = jogadores.get(i);
            jogadores.set(i, jogadores.get(melhorPosicao));
            jogadores.set(melhorPosicao, temporario);
        }
    }

    private int prioridadeStatus(Jogador jogador) {
        if (jogador.isEliminado()) return 0;
        if (jogador.isNaSerieB()) return 1;
        return 2;
    }

    private void exibirMaiorReceita(List<Jogador> jogadores) {

        Jogador maiorReceita = jogadores.get(0);

        for (Jogador jogador : jogadores) {

            if (jogador.getTotalRecebidoTaxas()
                    > maiorReceita.getTotalRecebidoTaxas()) {

                maiorReceita = jogador;
            }
        }

        System.out.println("\n========================================");
        System.out.println("       DESTAQUE EM TAXAS DE MANDO");
        System.out.println("========================================");

        System.out.println("Jogador: " + maiorReceita.getNome());

        System.out.printf("Total recebido: R$ %.2f%n",
                maiorReceita.getTotalRecebidoTaxas());
    }

    private void exibirMaiorTaxaCobrada(List<Clube> clubes) {

        if (clubes == null || clubes.isEmpty()) {
            return;
        }

        Clube clubeMaiorTaxa = null;

        for (Clube clube : clubes) {

            if (clubeMaiorTaxa == null
                    || clube.getMaiorTaxaCobrada()
                    > clubeMaiorTaxa.getMaiorTaxaCobrada()) {

                clubeMaiorTaxa = clube;
            }
        }

        System.out.println("\n========================================");
        System.out.println("         MAIOR TAXA DE MANDO");
        System.out.println("========================================");

        if (clubeMaiorTaxa.getMaiorTaxaCobrada() <= 0) {
            System.out.println("Nenhuma taxa de mando foi cobrada.");
            return;
        }

        System.out.println("Clube: " + clubeMaiorTaxa.getNome());

        System.out.printf("Maior taxa cobrada: R$ %.2f%n",
                clubeMaiorTaxa.getMaiorTaxaCobrada());
    }

    private void exibirResultadoFinal(List<Jogador> jogadores) {

        Jogador primeiro = jogadores.get(0);

        double maiorPatrimonio = calcularPatrimonio(primeiro);
        double maiorSaldo = primeiro.getSaldo();

        List<Jogador> vencedores = new ArrayList<>();

        for (Jogador jogador : jogadores) {

            if (prioridadeStatus(jogador) == prioridadeStatus(primeiro)
                    && calcularPatrimonio(jogador) == maiorPatrimonio
                    && jogador.getSaldo() == maiorSaldo) {

                vencedores.add(jogador);
            }
        }

        System.out.println("\n========================================");

        if (vencedores.size() == 1) {

            System.out.println("             CAMPEAO");
            System.out.println("========================================");

            System.out.println("Vencedor: " + primeiro.getNome());

            System.out.printf("Patrimonio: R$ %.2f%n",
                    maiorPatrimonio);

            System.out.println("Parabens pela conquista!");

        } else {

            System.out.println("              EMPATE");
            System.out.println("========================================");

            System.out.println("Jogadores vencedores:");

            for (Jogador jogador : vencedores) {
                System.out.println("- " + jogador.getNome());
            }

            System.out.printf("Patrimonio: R$ %.2f%n",
                    maiorPatrimonio);

            System.out.println("Os jogadores terminaram empatados!");
        }
    }
}


package servicos;

import modelo.Clube;
import modelo.Jogador;

public class RegrasFinanceiras {

    public boolean comprarClube(Jogador jogador, Clube clube) {

        if (jogador == null || clube == null) {
            System.out.println("Jogador ou clube invalido!");
            return false;
        }

        if (jogador.isEliminado()) {
            System.out.println("Jogador eliminado nao pode comprar clubes!");
            return false;
        }

        if (!clube.estaDisponivel()) {
            System.out.println("Este clube ja possui um proprietario!");
            return false;
        }

        if (jogador.getSaldo() < clube.getValorOriginal()) {
            System.out.println("Saldo insuficiente para comprar este clube!");
            return false;
        }

        jogador.retirarSaldo(clube.getValorOriginal());
        jogador.adicionarClube(clube);
        clube.setProprietario(jogador);

        System.out.println("\nClube comprado com sucesso!");
        System.out.println("Clube: " + clube.getNome());
        System.out.println("Valor: R$ " + clube.getValorOriginal());
        System.out.println("Novo saldo: R$ " + jogador.getSaldo());

        return true;
    }

    public boolean comprarClubeEmLeilao(Jogador jogador, Clube clube, double lance) {

        if (jogador == null || clube == null || jogador.isEliminado()
                || !clube.estaDisponivel() || lance <= 0
                || jogador.getSaldo() < lance) {
            return false;
        }

        jogador.retirarSaldo(lance);
        jogador.adicionarClube(clube);
        clube.setProprietario(jogador);

        System.out.println(jogador.getNome() + " venceu o leilao de "
                + clube.getNome() + " por R$ " + lance);
        return true;
    }

    public boolean cobrarTaxaMando(Jogador visitante, Clube clube) {

        if (visitante == null || clube == null) {
            System.out.println("Jogador ou clube invalido!");
            return false;
        }

        if (visitante.isEliminado()) {
            System.out.println("Jogador eliminado nao pode pagar taxas!");
            return false;
        }

        Jogador proprietario = clube.getProprietario();

        if (proprietario == null) {
            System.out.println("Este clube nao possui proprietario.");
            return false;
        }

        if (proprietario == visitante) {
            System.out.println("O jogador esta em seu proprio clube!");
            return false;
        }

        double taxa = clube.calcularTaxaMando();

        System.out.println("\n=== COBRANCA DE TAXA DE MANDO ===");
        System.out.println("Clube: " + clube.getNome());
        System.out.println("Visitante: " + visitante.getNome());
        System.out.println("Proprietario: " + proprietario.getNome());
        System.out.println("Taxa: R$ " + taxa);

        boolean pagamentoRealizado =
                realizarPagamento(visitante, proprietario, taxa);

        if (pagamentoRealizado) {
            visitante.registrarTaxaPaga(taxa);
            proprietario.registrarTaxaRecebida(taxa);
            clube.registrarTaxaCobrada(taxa);
        }

        // Toda visita de adversario valoriza o mando, mesmo que haja falencia.
        clube.aumentarMultiplicador();
        System.out.println("Proxima taxa: R$ " + clube.calcularTaxaMando());

        return pagamentoRealizado;
    }

    public boolean venderClubeAoBanco(Jogador jogador, Clube clube) {

        if (jogador == null || clube == null) {
            System.out.println("Jogador ou clube invalido!");
            return false;
        }

        if (jogador.isEliminado()) {
            System.out.println("Jogador eliminado nao pode vender clubes!");
            return false;
        }

        if (clube.getProprietario() != jogador) {
            System.out.println("Este clube nao pertence ao jogador!");
            return false;
        }

        double valorVenda = clube.getValorOriginal() * 0.5;

        jogador.adicionarSaldo(valorVenda);
        jogador.removerClube(clube);

        clube.setProprietario(null);
        clube.resetarMultiplicador();

        System.out.println("\nClube vendido ao banco!");
        System.out.println("Clube: " + clube.getNome());
        System.out.println("Valor recebido: R$ " + valorVenda);
        System.out.println("Novo saldo: R$ " + jogador.getSaldo());

        return true;
    }

    public boolean venderClubesAteTerSaldo(
            Jogador jogador, double valorNecessario) {

        if (jogador == null || valorNecessario < 0) {
            System.out.println("Dados invalidos!");
            return false;
        }

        if (jogador.isEliminado()) {
            System.out.println("Jogador eliminado!");
            return false;
        }

        while (jogador.getSaldo() < valorNecessario
                && !jogador.getClubes().isEmpty()) {

            Clube menorClube = null;

            for (Clube clube : jogador.getClubes()) {

                if (menorClube == null
                        || clube.getValorOriginal()
                        < menorClube.getValorOriginal()) {

                    menorClube = clube;
                }
            }

            System.out.println("\nO jogador precisa vender um clube.");
            System.out.println("Clube escolhido: " + menorClube.getNome());

            venderClubeAoBanco(jogador, menorClube);
        }

        if (jogador.getSaldo() >= valorNecessario) {
            System.out.println("\nSaldo suficiente para realizar o pagamento!");
            return true;
        }

        System.out.println("\nO jogador vendeu todos os seus clubes, mas ainda nao possui saldo suficiente.");
        return false;
    }

    public boolean realizarPagamento(
            Jogador devedor, Jogador credor, double valor) {

        if (devedor == null || valor < 0) {
            System.out.println("Dados invalidos para pagamento!");
            return false;
        }

        if (devedor.isEliminado()) {
            System.out.println("Jogador eliminado nao pode pagar!");
            return false;
        }

        if (devedor.getSaldo() < valor) {

            System.out.println("\nSaldo insuficiente!");
            System.out.println("Iniciando venda de clubes...");

            boolean conseguiuSaldo =
                    venderClubesAteTerSaldo(devedor, valor);

            if (!conseguiuSaldo) {
                eliminarJogador(devedor, credor);
                return false;
            }
        }

        devedor.retirarSaldo(valor);

        if (credor != null) {
            credor.adicionarSaldo(valor);
        }

        System.out.println("\nPagamento realizado!");
        System.out.println("Valor pago: R$ " + valor);
        System.out.println("Saldo restante: R$ " + devedor.getSaldo());

        return true;
    }

    private void eliminarJogador(Jogador jogador, Jogador credor) {

        System.out.println("\n=== JOGADOR ELIMINADO ===");

        if (credor != null) {
            credor.adicionarSaldo(jogador.getSaldo());

            System.out.println("Saldo restante transferido ao credor: R$ "
                    + jogador.getSaldo());
        }

        jogador.retirarSaldo(jogador.getSaldo());

        for (int i = jogador.getClubes().size() - 1; i >= 0; i--) {

            Clube clube = jogador.getClubes().get(i);

            clube.setProprietario(null);
            clube.resetarMultiplicador();

            jogador.removerClube(clube);
        }

        jogador.eliminar();

        System.out.println(jogador.getNome() + " foi eliminado do jogo.");
        System.out.println("Saldo final: R$ " + jogador.getSaldo());
        System.out.println("Clubes restantes: " + jogador.getClubes().size());
    }

    public void cobrarFolhaPagamento(Jogador jogador) {

        if (jogador == null || jogador.isEliminado()) {
            return;
        }

        System.out.println("\n=== FOLHA DE PAGAMENTO ===");
        System.out.println("Jogador: " + jogador.getNome());

        double total = 0.0;

        for (Clube clube : jogador.getClubes()) {

            double valor = clube.getValorOriginal() * 0.01;

            total += valor;

            System.out.println(
                    clube.getNome() + ": R$ " + valor
            );
        }

        System.out.println("Total da folha: R$ " + total);

        if (total > 0) {
            realizarPagamento(jogador, null, total);
        } else {
            System.out.println("O jogador nao possui clubes.");
        }
    }

    public void receberPremioTitulo(Jogador jogador) {

        if (jogador == null || jogador.isEliminado()) {
            return;
        }

        System.out.println("\n=== PREMIO DO TITULO ===");
        System.out.println("Jogador: " + jogador.getNome());

        double total = 0.0;

        for (Clube clube : jogador.getClubes()) {

            double premio = clube.getValorOriginal() * 0.02;

            total += premio;

            System.out.println(
                    clube.getNome() + ": R$ " + premio
            );
        }

        System.out.println("Premio total: R$ " + total);

        if (total > 0) {

            jogador.adicionarSaldo(total);

            System.out.println("Premio recebido com sucesso!");
            System.out.println("Novo saldo: R$ " + jogador.getSaldo());

        } else {
            System.out.println("O jogador nao possui clubes.");
        }
    }
}

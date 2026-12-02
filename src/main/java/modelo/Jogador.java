
package modelo;

import estruturas.No;
import java.util.ArrayList;
import java.util.List;

public class Jogador {

    private static final double SALDO_INICIAL = 1_000_000.0;

    private String nome;
    private double saldo;
    private List<Clube> clubes;
    private No posicaoAtual;
    private int temporadasCompletas;
    private int voltasPendentes;
    private boolean eliminado;
    private boolean naSerieB;
    private int tentativasSerieB;
    private int totalRebaixamentos;
    private double totalRecebidoTaxas;
    private double totalPagoTaxas;

    public Jogador(String nome) {
        this(nome, SALDO_INICIAL);
    }

    public Jogador(String nome, double saldoInicial) {
        this.nome = nome;
        this.saldo = saldoInicial > 0 ? saldoInicial : SALDO_INICIAL;
        this.clubes = new ArrayList<>();
        this.posicaoAtual = null;
        this.temporadasCompletas = 0;
        this.voltasPendentes = 0;
        this.eliminado = false;
        this.naSerieB = false;
        this.tentativasSerieB = 0;
        this.totalRebaixamentos = 0;
        this.totalRecebidoTaxas = 0.0;
        this.totalPagoTaxas = 0.0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public List<Clube> getClubes() {
        return clubes;
    }

    public No getPosicaoAtual() {
        return posicaoAtual;
    }

    public int getTemporadasCompletas() {
        return temporadasCompletas;
    }

    public int getVoltasPendentes() {
        return voltasPendentes;
    }

    public boolean isEliminado() {
        return eliminado;
    }

    public boolean isNaSerieB() {
        return naSerieB;
    }

    public int getTentativasSerieB() {
        return tentativasSerieB;
    }

    public int getTotalRebaixamentos() {
        return totalRebaixamentos;
    }

    public void rebaixar() {
        if (!eliminado && !naSerieB) {
            naSerieB = true;
            tentativasSerieB = 0;
            totalRebaixamentos++;
        }
    }

    public void registrarTentativaSerieB() {
        if (naSerieB) tentativasSerieB++;
    }

    public void retornarSerieA() {
        naSerieB = false;
        tentativasSerieB = 0;
    }

    public double getTotalRecebidoTaxas() {
        return totalRecebidoTaxas;
    }

    public double getTotalPagoTaxas() {
        return totalPagoTaxas;
    }

    public void setPosicaoAtual(No posicaoAtual) {
        this.posicaoAtual = posicaoAtual;
    }

    public void adicionarSaldo(double valor) {
        saldo += valor;
    }

    public void retirarSaldo(double valor) {
        saldo -= valor;
    }

    public void adicionarClube(Clube clube) {
        if (clube != null && !clubes.contains(clube)) {
            clubes.add(clube);
        }
    }

    public void removerClube(Clube clube) {
        clubes.remove(clube);
    }

    public void adicionarTemporada() {
        temporadasCompletas++;
    }

    public void adicionarVoltaPendente() {
        voltasPendentes++;
    }

    public void removerVoltaPendente() {
        if (voltasPendentes > 0) {
            voltasPendentes--;
        }
    }

    public void registrarTaxaRecebida(double valor) {
        totalRecebidoTaxas += valor;
    }

    public void registrarTaxaPaga(double valor) {
        totalPagoTaxas += valor;
    }

    public void eliminar() {
        eliminado = true;
    }
}

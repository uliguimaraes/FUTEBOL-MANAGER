
package modelo;

public class Clube {

    private String nome;
    private double valorOriginal;
    private double taxaMandoBase;
    private double multiplicador;
    private Jogador proprietario;
    private double maiorTaxaCobrada;

    public Clube(String nome, double valorOriginal, double taxaMandoBase) {
        this.nome = nome;
        this.valorOriginal = valorOriginal;
        this.taxaMandoBase = taxaMandoBase;
        this.multiplicador = 1.0;
        this.proprietario = null;
        this.maiorTaxaCobrada = 0.0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) this.nome = nome.trim();
    }

    public void setValorOriginal(double valorOriginal) {
        if (valorOriginal > 0) this.valorOriginal = valorOriginal;
    }

    public void setTaxaMandoBase(double taxaMandoBase) {
        if (taxaMandoBase > 0) this.taxaMandoBase = taxaMandoBase;
    }

    public double getValorOriginal() {
        return valorOriginal;
    }

    public double getTaxaMandoBase() {
        return taxaMandoBase;
    }

    public double getMultiplicador() {
        return multiplicador;
    }

    public Jogador getProprietario() {
        return proprietario;
    }

    public double getMaiorTaxaCobrada() {
        return maiorTaxaCobrada;
    }

    public void setProprietario(Jogador proprietario) {
        this.proprietario = proprietario;
    }

    public void aumentarMultiplicador() {
        if (multiplicador < 2.0) {
            multiplicador = Math.round(
                    (multiplicador + 0.1) * 10.0
            ) / 10.0;
        }
    }

    public void resetarMultiplicador() {
        this.multiplicador = 1.0;
    }

    public double calcularTaxaMando() {
        return Math.round(
                taxaMandoBase * multiplicador * 100.0
        ) / 100.0;
    }

    public void registrarTaxaCobrada(double valor) {
        if (valor > maiorTaxaCobrada) {
            maiorTaxaCobrada = valor;
        }
    }

    public boolean estaDisponivel() {
        return proprietario == null;
    }
}

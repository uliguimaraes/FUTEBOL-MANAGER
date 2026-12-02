
package modelo;

public class Casa {

    public enum Tipo {
        INICIO,
        SORTE,
        AZAR,
        FOLHA_PAGAMENTO,
        SERIE_B,
        LEILAO,
        PREMIO_TITULO,
        CLUBE
    }

    private Tipo tipo;
    private String nome;
    private Clube clube;

    public Casa(Tipo tipo, String nome) {
        this.tipo = tipo;
        this.nome = nome;
        this.clube = null;
    }

    public Casa(Clube clube) {
        this.tipo = Tipo.CLUBE;
        this.nome = clube.getNome();
        this.clube = clube;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String getNome() {
        return nome;
    }

    public Clube getClube() {
        return clube;
    }
}

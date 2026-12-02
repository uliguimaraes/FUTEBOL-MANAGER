package modelo;

public class Carta {

    public enum Tipo {
        AVANCAR,
        RETROCEDER,
        GANHAR_DINHEIRO,
        PERDER_DINHEIRO,
        REBAIXAR
    }

    private String descricao;
    private Tipo tipo;
    private int quantidade;

    public Carta(String descricao, Tipo tipo, int quantidade) {
        this.descricao = descricao;
        this.tipo = tipo;
        this.quantidade = quantidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }
}


package estruturas;

public class FilaHistorico {

    private NoHistorico inicio;
    private NoHistorico fim;
    private int quantidade;

    private static final int LIMITE = 10;

    public FilaHistorico() {
        this.inicio = null;
        this.fim = null;
        this.quantidade = 0;
    }

    public void adicionar(String registro) {

        NoHistorico novoNo = new NoHistorico(registro);

        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.setProximo(novoNo);
            fim = novoNo;
        }

        quantidade++;

        if (quantidade > LIMITE) {
            removerMaisAntigo();
        }
    }

    private void removerMaisAntigo() {

        if (estaVazia()) {
            return;
        }

        inicio = inicio.getProximo();
        quantidade--;

        if (inicio == null) {
            fim = null;
        }
    }

    public void exibirHistorico() {

        if (estaVazia()) {
            System.out.println("Historico vazio.");
            return;
        }

        System.out.println("\n===== HISTORICO DAS JOGADAS =====");

        NoHistorico atual = inicio;
        int posicao = 1;

        while (atual != null) {
            System.out.println(posicao + ". " + atual.getRegistro());
            atual = atual.getProximo();
            posicao++;
        }
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int getQuantidade() {
        return quantidade;
    }
}


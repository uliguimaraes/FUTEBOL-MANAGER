
package estruturas;

import modelo.Casa;

public class ListaCircularDuplamenteLigada {

    private No inicio;
    private No fim;
    private int tamanho;

    public ListaCircularDuplamenteLigada() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    // Adiciona uma casa ao final do tabuleiro
    public void adicionar(Casa casa) {

        if (casa == null) {
            throw new IllegalArgumentException("Casa invalida!");
        }

        No novo = new No(casa);

        if (inicio == null) {
            inicio = novo;
            fim = novo;

            novo.setProximo(novo);
            novo.setAnterior(novo);

        } else {
            novo.setAnterior(fim);
            novo.setProximo(inicio);

            fim.setProximo(novo);
            inicio.setAnterior(novo);

            fim = novo;
        }

        tamanho++;
    }

    // Retorna a primeira casa
    public No getInicio() {
        return inicio;
    }

    // Retorna a ultima casa
    public No getFim() {
        return fim;
    }

    // Retorna a quantidade de casas
    public int getTamanho() {
        return tamanho;
    }

    // Verifica se o tabuleiro esta vazio
    public boolean estaVazia() {
        return inicio == null;
    }

    // Percorre o tabuleiro para frente
    public void exibirFrente() {

        if (estaVazia()) {
            System.out.println("Tabuleiro vazio!");
            return;
        }

        No atual = inicio;

        do {
            System.out.println(atual.getCasa().getNome());
            atual = atual.getProximo();

        } while (atual != inicio);
    }

    // Percorre o tabuleiro para tras
    public void exibirTras() {

        if (estaVazia()) {
            System.out.println("Tabuleiro vazio!");
            return;
        }

        No atual = fim;

        do {
            System.out.println(atual.getCasa().getNome());
            atual = atual.getAnterior();

        } while (atual != fim);
    }
}


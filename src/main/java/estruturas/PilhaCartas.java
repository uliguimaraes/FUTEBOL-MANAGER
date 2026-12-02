package estruturas;

import modelo.Carta;

public class PilhaCartas {

    private NoCarta topo;

    public PilhaCartas() {
        this.topo = null;
    }

    public void empilhar(Carta carta) {

        NoCarta novoNo = new NoCarta(carta);

        novoNo.setProximo(topo);

        topo = novoNo;
    }

    public Carta desempilhar() {

        if (estaVazia()) {
            return null;
        }

        Carta carta = topo.getCarta();

        topo = topo.getProximo();

        return carta;
    }

    public boolean estaVazia() {
        return topo == null;
    }
}
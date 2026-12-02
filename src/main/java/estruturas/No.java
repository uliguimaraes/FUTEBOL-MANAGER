
package estruturas;

import modelo.Casa;

public class No {

    private Casa casa;
    private No proximo;
    private No anterior;

    public No(Casa casa) {
        this.casa = casa;
        this.proximo = null;
        this.anterior = null;
    }

    public Casa getCasa() {
        return casa;
    }

    public void setCasa(Casa casa) {
        this.casa = casa;
    }

    public No getProximo() {
        return proximo;
    }

    public void setProximo(No proximo) {
        this.proximo = proximo;
    }

    public No getAnterior() {
        return anterior;
    }

    public void setAnterior(No anterior) {
        this.anterior = anterior;
    }
}


package estruturas;

public class NoHistorico {

    private String registro;
    private NoHistorico proximo;

    public NoHistorico(String registro) {
        this.registro = registro;
        this.proximo = null;
    }

    public String getRegistro() {
        return registro;
    }

    public NoHistorico getProximo() {
        return proximo;
    }

    public void setProximo(NoHistorico proximo) {
        this.proximo = proximo;
    }
}

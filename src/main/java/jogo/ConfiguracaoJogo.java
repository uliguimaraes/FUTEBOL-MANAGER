package jogo;

/**
 * Configuracoes ajustaveis de uma partida.
 * Os valores padrao seguem o enunciado do projeto.
 */
public class ConfiguracaoJogo {
    private double saldoInicial = 1_000_000.0;
    private double patrocinioPorVolta = 100_000.0;
    private int limiteRodadas = 60;
    private int limiteHistorico = 10;
    private Long sementeAleatoria = null;

    public double getSaldoInicial() { return saldoInicial; }
    public double getPatrocinioPorVolta() { return patrocinioPorVolta; }
    public int getLimiteRodadas() { return limiteRodadas; }
    public int getLimiteHistorico() { return limiteHistorico; }
    public boolean possuiSementeConfigurada() { return sementeAleatoria != null; }
    public long getSementeAleatoria() { return sementeAleatoria == null ? 0L : sementeAleatoria; }
    public void setSementeAleatoria(long semente) { sementeAleatoria = semente; }
    public void limparSementeAleatoria() { sementeAleatoria = null; }

    public boolean setSaldoInicial(double valor) {
        if (valor <= 0) return false;
        saldoInicial = valor;
        return true;
    }
    public boolean setPatrocinioPorVolta(double valor) {
        if (valor <= 0) return false;
        patrocinioPorVolta = valor;
        return true;
    }
    public boolean setLimiteRodadas(int valor) {
        if (valor <= 0) return false;
        limiteRodadas = valor;
        return true;
    }
    public boolean setLimiteHistorico(int valor) {
        if (valor <= 0) return false;
        limiteHistorico = valor;
        return true;
    }
}

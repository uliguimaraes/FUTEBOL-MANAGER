
package jogo;

import estruturas.PilhaCartas;
import modelo.Carta;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Baralho {

    private PilhaCartas cartasSorteio;
    private PilhaCartas cartasDescarte;
    private Random random;

    public Baralho() {
        cartasSorteio = new PilhaCartas();
        cartasDescarte = new PilhaCartas();
        random = new Random();

        criarCartas();
    }

    private void criarCartas() {

        Carta[] cartas = {
                new Carta("Avance 2 casas", Carta.Tipo.AVANCAR, 2),
                new Carta("Avance 3 casas", Carta.Tipo.AVANCAR, 3),
                new Carta("Avance 1 casa", Carta.Tipo.AVANCAR, 1),
                new Carta("Ganhe R$ 50.000", Carta.Tipo.GANHAR_DINHEIRO, 50000),
                new Carta("Ganhe R$ 100.000", Carta.Tipo.GANHAR_DINHEIRO, 100000),
                new Carta("Ganhe R$ 150.000", Carta.Tipo.GANHAR_DINHEIRO, 150000),

                new Carta("Volte 2 casas", Carta.Tipo.RETROCEDER, 2),
                new Carta("Volte 3 casas", Carta.Tipo.RETROCEDER, 3),
                new Carta("Volte 1 casa", Carta.Tipo.RETROCEDER, 1),
                new Carta("Pague R$ 50.000", Carta.Tipo.PERDER_DINHEIRO, 50000),
                new Carta("Pague R$ 100.000", Carta.Tipo.PERDER_DINHEIRO, 100000),
                new Carta("Pague R$ 150.000", Carta.Tipo.PERDER_DINHEIRO, 150000),
                new Carta("Va para a Serie B", Carta.Tipo.REBAIXAR, 0)
        };

        embaralhar(cartas);

        for (int i = 0; i < cartas.length; i++) {
            cartasSorteio.empilhar(cartas[i]);
        }
    }

    private void embaralhar(Carta[] cartas) {

        for (int i = cartas.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            Carta temporaria = cartas[i];
            cartas[i] = cartas[j];
            cartas[j] = temporaria;
        }
    }
    // Construtor utilizado nos testes controlados
    public Baralho(Carta... cartasTeste) {

        this.cartasSorteio = new PilhaCartas();
        this.cartasDescarte = new PilhaCartas();
        this.random = new Random();

        if (cartasTeste != null) {
            for (int i = cartasTeste.length - 1; i >= 0; i--) {
                cartasSorteio.empilhar(cartasTeste[i]);
            }
        }
    }

    public Carta comprarCarta() {

        if (cartasSorteio.estaVazia()) {
            reembaralharDescarte();
        }

        return cartasSorteio.desempilhar();
    }

    public void descartarCarta(Carta carta) {

        if (carta != null) {
            cartasDescarte.empilhar(carta);
        }
    }

    private void reembaralharDescarte() {

        if (cartasDescarte.estaVazia()) {
            return;
        }

        List<Carta> cartas = new ArrayList<>();
        while (!cartasDescarte.estaVazia()) {
            cartas.add(cartasDescarte.desempilhar());
        }
        Carta[] cartasDisponiveis = cartas.toArray(new Carta[0]);

        embaralhar(cartasDisponiveis);

        for (int i = 0; i < cartasDisponiveis.length; i++) {
            cartasSorteio.empilhar(cartasDisponiveis[i]);
        }

        System.out.println("\nO baralho foi embaralhado novamente!");
    }
}

# Futebol Manager

Projeto acadêmico desenvolvido em Java para a disciplina de Algoritmos e Estruturas de Dados, do curso de Análise e Desenvolvimento de Sistemas da ULBRA – Campus Torres.

## Integrantes

- Ulisses Fernandes Guimarães
- Leonardo Borba

## Sobre o projeto

O Futebol Manager é um jogo de tabuleiro em console no qual os participantes administram recursos financeiros, compram clubes, pagam e recebem taxas de mando de campo e disputam o maior patrimônio ao final da partida.

O tabuleiro possui uma casa para cada clube cadastrado e seis casas especiais: Início, Sorte/Revés, Folha Salarial, Série B, Leilão e Premiação de Títulos. O limite padrão é de 60 rodadas.

## Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Estruturas de dados implementadas manualmente

## Estruturas de dados

O projeto utiliza:

- **Lista duplamente ligada circular:** estrutura utilizada para representar o tabuleiro e permitir movimentações nos dois sentidos.
- **Pilha:** utilizada para o baralho de cartas e a pilha de descarte.
- **Fila:** utilizada para organizar a ordem dos jogadores e armazenar o histórico das jogadas.

## Funcionalidades implementadas

- Movimentação dos jogadores pelo tabuleiro.
- Lançamento de dois dados.
- Compra de clubes.
- Cobrança e pagamento de taxas de mando de campo.
- Valorização das taxas de mando.
- Cartas de Sorte ou Azar.
- Folha salarial e premiação de títulos.
- Patrocínio ao completar uma volta.
- Controle de voltas pendentes.
- Venda forçada de clubes em situações de dívida.
- Eliminação por falência.
- Histórico das últimas 10 jogadas.
- Classificação por patrimônio.
- Relatório final e definição do campeão.
- Encerramento após 60 rodadas.

## Organização do projeto

O código está organizado em pacotes, separando as responsabilidades:

- `modelo`: classes que representam jogadores, clubes, casas e cartas.
- `estruturas`: implementações das estruturas de dados.
- `jogo`: controle da partida, tabuleiro, turnos e movimentação.
- `servicos`: regras financeiras.
- `Main.java`: ponto de entrada da aplicação.

## Como executar

1. Abra o projeto no IntelliJ IDEA.
2. Configure um JDK compatível com o projeto.
3. Localize a classe `Main.java`.
4. Execute o método `main`.

## Testes realizados

Foi executada uma partida com três jogadores até o limite de 60 rodadas, verificando o funcionamento dos turnos, movimentações, cartas, histórico e relatório final.

Também foram realizados testes de compra de clubes, cobrança de taxas de mando, venda forçada e eliminação por falência.

## Uso de inteligência artificial

Foram utilizadas ferramentas de inteligência artificial como apoio ao desenvolvimento, revisão de código, identificação e correção de erros e compreensão das estruturas de dados e regras do jogo.

Os integrantes devem revisar e validar a versão final no ambiente local antes da entrega.

## Contexto acadêmico

Trabalho desenvolvido em dupla para a disciplina de Algoritmos e Estruturas de Dados — ADS, ULBRA Campus Torres.

# Futebol Manager

Jogo de tabuleiro em console desenvolvido em Java para a disciplina de **Algoritmos e Estruturas de Dados**, do curso de Análise e Desenvolvimento de Sistemas da **ULBRA – Campus Torres**.

## Integrantes

- **Ulisses Fernandes Guimarães**
- **Leonardo Borba**

## Objetivo

Simular uma competição entre jogadores que percorrem um tabuleiro de clubes de futebol. Durante a partida, os participantes administram seus saldos, compram clubes, pagam e recebem taxas de mando, participam de leilões e podem ser rebaixados para a Série B. Ao final, vence quem alcançar o maior patrimônio, conforme os critérios de desempate do jogo.

## Tecnologias e ferramentas

- Java 17 ou superior
- Maven para compilação
- IntelliJ IDEA (ambiente de desenvolvimento)
- Git e GitHub para versionamento

O projeto não utiliza bibliotecas externas para implementar as estruturas de dados exigidas.

## Estruturas de dados

As estruturas abaixo foram implementadas manualmente no pacote `estruturas`:

- **Lista circular duplamente ligada:** representa o tabuleiro e permite movimentação nos sentidos horário e anti-horário.
- **Pilhas encadeadas:** controlam o baralho de cartas e a pilha de descarte.
- **Fila de jogadores:** mantém a ordem de participação nos turnos.
- **Fila de histórico:** armazena as últimas jogadas, respeitando a capacidade configurada.
- **Fila da Série B:** organiza os clubes/jogadores rebaixados de acordo com as regras implementadas.

Não são utilizadas as classes prontas `LinkedList`, `Queue` ou `Stack` para substituir essas estruturas.

## Funcionalidades

### Cadastros e configurações

- Cadastro, listagem, edição e remoção de jogadores (mínimo de 2 e máximo de 6).
- Cadastro, listagem, edição e remoção de clubes (mínimo de 10 e máximo de 40).
- Validação de nomes e valores informados.
- Configuração do saldo inicial, patrocínio por volta, limite de rodadas e capacidade do histórico.
- Configuração de semente aleatória para repetir sequências de testes.
- Opção para carregar dados pré-cadastrados de teste.

### Partida

- Tabuleiro com clubes e casas especiais.
- Lançamento de dois dados e movimentação casa a casa.
- Recebimento de patrocínio ao completar voltas, considerando voltas pendentes.
- Compra de clubes e cobrança de taxas de mando.
- Valorização progressiva das taxas de mando.
- Leilão de clubes sem proprietário.
- Cartas de Sorte e Azar, com pilha de descarte e reembaralhamento.
- Pagamento de folha salarial e premiação por títulos.
- Rebaixamento para a Série B e tentativas de retorno à Série A.
- Venda forçada de clubes para quitar dívidas e eliminação por falência.
- Histórico limitado pela quantidade definida nas configurações.

### Encerramento e relatório

- Encerramento pelo limite configurado de rodadas ou quando restar apenas um jogador não eliminado.
- Classificação por patrimônio, realizada por ordenação manual.
- Relatório com saldos, patrimônio, clubes, taxas pagas e recebidas e situação dos participantes.
- Identificação do campeão e aplicação dos critérios de desempate.

## Organização do código

```text
src/main/java/
├── Main.java
├── estruturas/   # Lista, pilhas e filas implementadas manualmente
├── jogo/          # Menu, tabuleiro, dados, baralho, turnos e relatório
├── modelo/        # Jogador, Clube, Casa e Carta
└── servicos/      # Regras financeiras
```

## Como executar

### Pelo IntelliJ IDEA

1. Clone ou baixe este repositório.
2. Abra a pasta do projeto no IntelliJ IDEA.
3. Configure um JDK 17 ou superior.
4. Aguarde o carregamento do projeto Maven.
5. Abra `src/main/java/Main.java` e execute a classe.

### Pelo terminal

Na pasta raiz do projeto, execute:

```bash
mvn clean test
```

Para iniciar a aplicação após compilar:

```bash
mvn -q package
java -cp target/classes Main
```

## Menu inicial

Ao iniciar, o programa apresenta opções para:

1. Cadastrar jogador.
2. Listar jogadores.
3. Alterar nome de jogador.
4. Remover jogador.
5. Exibir tabuleiro e clubes.
6. Gerenciar clubes.
7. Configurar partida.
8. Iniciar partida.
9. Carregar dados pré-cadastrados de teste.
0. Sair.

É necessário cadastrar pelo menos dois jogadores antes de iniciar a partida.

## Verificação e evidências

O repositório possui uma rotina do GitHub Actions que compila o projeto automaticamente a cada atualização. Essa verificação confirma a compilação, mas não substitui a execução e a validação funcional no computador dos integrantes.

Antes da entrega, executar o programa no IntelliJ e registrar capturas de tela reais dos principais cenários, incluindo:

- menu e cadastros;
- configuração e início da partida;
- movimentação, compra de clubes e taxas de mando;
- cartas e leilão;
- rebaixamento, fila da Série B e retorno;
- pagamento de despesas, venda forçada e falência;
- histórico e relatório final.

As imagens devem ser obtidas durante a execução real do sistema. Não utilizar capturas simuladas.

## Uso de inteligência artificial

Ferramentas de inteligência artificial foram utilizadas como apoio ao estudo das estruturas de dados, desenvolvimento e revisão de código, investigação de erros e organização da documentação. Os integrantes são responsáveis por revisar, compreender e validar o código apresentado.

## Contexto acadêmico

Projeto semestral desenvolvido em dupla para a disciplina de **Algoritmos e Estruturas de Dados**, do curso de ADS da **ULBRA – Campus Torres**.

# Documentação técnica — Futebol Manager

## Identificação
- Disciplina: Algoritmos e Estruturas de Dados
- Curso: Análise e Desenvolvimento de Sistemas — ULBRA Torres
- Integrantes: Ulisses Fernandes Guimarães e Leonardo Borba
- Linguagem: Java 17

## Objetivo
Simular, em console, um jogo de administração de clubes de futebol. Os participantes movimentam seus peões pelo tabuleiro, administram saldo, compram clubes e pagam ou recebem taxas de mando.

## Organização do código
| Pacote | Responsabilidade |
|---|---|
| `modelo` | Entidades Jogador, Clube, Casa e Carta |
| `estruturas` | Lista circular duplamente ligada, pilhas e filas implementadas manualmente |
| `jogo` | Tabuleiro, dados, baralho, movimentação, turnos, menus e relatório |
| `servicos` | Regras financeiras |
| raiz | Classe de inicialização `Main` |

## Estruturas de dados
- **Lista circular duplamente ligada:** representa as casas do tabuleiro e permite percorrer em ambos os sentidos.
- **Pilhas encadeadas:** mantêm as cartas disponíveis e as cartas descartadas.
- **Fila encadeada de jogadores:** controla a ordem dos turnos.
- **Fila encadeada de histórico:** mantém os registros mais recentes da partida.
- **Fila encadeada da Série B:** mantém o controle dos jogadores rebaixados.

As estruturas de lista ligada, pilha e fila utilizadas nas regras do jogo foram implementadas manualmente no pacote `estruturas`, sem depender das implementações prontas equivalentes da biblioteca Java.

## Funcionalidades implementadas no projeto
- Menu principal com cadastro, listagem, edição e remoção de jogadores, respeitando o limite de 2 a 6 participantes.
- Cadastro, listagem, edição e remoção de clubes, respeitando os limites de 10 a 40 clubes.
- Configurações da partida: saldo inicial, patrocínio por volta, limite de rodadas, capacidade do histórico e semente aleatória reproduzível.
- Tabuleiro com clubes e casas especiais.
- Lançamento de dois dados e movimentação casa a casa.
- Patrocínio ao completar volta, considerando voltas pendentes.
- Compra de clubes disponíveis e cobrança progressiva de taxa de mando.
- Leilão de clube sem proprietário, com uma oferta por participante e lance mínimo de 50% do valor original.
- Casa Série B e carta de rebaixamento, com fila manual dos rebaixados.
- Tentativa de retorno à Série A com dados iguais ou liberação após três tentativas.
- Folha de pagamento, prêmio por títulos e cartas de sorte/azar.
- Venda de clubes para cobrir dívidas e eliminação por falência.
- Histórico limitado à quantidade configurada de registros.
- Classificação manual por patrimônio, com critérios de desempate e relatório final.

## Parâmetros padrão
- Saldo inicial: R$ 1.000.000,00.
- Patrocínio por volta: R$ 100.000,00.
- Limite de partida: 60 rodadas.
- Histórico: 10 registros.

Os parâmetros podem ser alterados pelo menu de configuração antes da partida. A semente aleatória permite repetir sequências para apoiar testes.

## Compilação e execução

O projeto utiliza Maven para padronizar a compilação e a verificação automatizada. Não há dependências externas de execução.

Na raiz do repositório:

```bash
mvn clean test
mvn -q package
java -cp target/classes Main
```

No IntelliJ IDEA:
1. Abra a pasta do projeto.
2. Aguarde a sincronização do Maven.
3. Configure um JDK 17 ou superior.
4. Execute a classe `Main`, localizada em `src/main/java`.

O GitHub Actions executa a verificação de compilação a cada atualização da branch de desenvolvimento. A aprovação dessa etapa confirma a compilação no ambiente de CI, mas não substitui a execução funcional e a conferência das regras pelos integrantes.

## Roteiro de validação e evidências
As capturas de tela devem ser produzidas durante a execução real do programa pelos integrantes. Não devem ser utilizadas imagens simuladas ou criadas artificialmente para representar resultados de execução.

1. Inicialização e exibição do menu e tabuleiro.
2. Cadastro, edição, remoção e listagem de jogadores.
3. Gerenciamento de clubes e validação dos limites.
4. Alteração das configurações e repetição de uma sequência usando a mesma semente.
5. Lançamento dos dados e movimentação pelo tabuleiro.
6. Compra de clube e cobrança de taxa de mando.
7. Pagamento de folha salarial e prêmio por títulos.
8. Compra, descarte e resolução de cartas.
9. Venda forçada de clube e eliminação por falência.
10. Histórico limitado à quantidade configurada.
11. Leilão de clubes e validação do lance mínimo.
12. Rebaixamento, fila da Série B e retorno à Série A.
13. Relatório e classificação final.

Para cada evidência, incluir número da figura, descrição do cenário, resultado observado e breve relação com a regra do enunciado. Só registrar como validado aquilo que foi efetivamente executado.

## Declaração de uso de IA
Ferramentas de inteligência artificial foram utilizadas como apoio para estudar estruturas de dados, revisar implementações, investigar erros e organizar a documentação. Os integrantes são responsáveis por revisar, compreender, testar e apresentar o código entregue.

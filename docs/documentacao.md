# Documentação técnica — Futebol Manager

## Identificação
- Disciplina: Algoritmos e Estruturas de Dados
- Curso: Análise e Desenvolvimento de Sistemas — ULBRA Torres
- Integrantes: Ulisses Fernandes Guimarães e Leonardo Borba
- Linguagem: Java (compatibilidade definida em Java 17)

## Objetivo
Simular, em console, um jogo de administração de clubes de futebol. Os participantes movimentam seus peões pelo tabuleiro, administram saldo, compram clubes e pagam ou recebem taxas de mando.

## Organização do código
| Pacote | Responsabilidade |
|---|---|
| `modelo` | Entidades Jogador, Clube, Casa e Carta |
| `estruturas` | Lista circular duplamente ligada, pilhas e filas implementadas manualmente |
| `jogo` | Tabuleiro, dados, baralho, movimentação, turnos e relatório |
| `servicos` | Regras financeiras |
| raiz | Classe de inicialização `Main` |

## Estruturas de dados
- **Lista circular duplamente ligada:** representa as casas do tabuleiro e permite percorrer em ambos os sentidos.
- **Pilha encadeada:** mantém as cartas disponíveis e as cartas descartadas.
- **Fila encadeada de jogadores:** controla a ordem dos turnos.
- **Fila encadeada de histórico:** mantém os registros mais recentes da partida.

As estruturas obrigatórias são implementadas nas classes do pacote `estruturas`, sem utilizar as implementações prontas de fila, pilha ou lista ligada da biblioteca Java.

## Regras já presentes no código
- Tabuleiro com 24 casas e 20 clubes.
- Lançamento de dois dados e movimentação casa a casa.
- Patrocínio ao completar volta, considerando voltas pendentes.
- Compra de clubes disponíveis e cobrança progressiva de taxa de mando.
- Folha de pagamento, prêmio por títulos e cartas de sorte/azar.
- Venda de clubes para cobrir dívidas e eliminação por falência.
- Registro limitado às últimas dez jogadas.
- Classificação manual por patrimônio e relatório final.

## Compilação
O projeto utiliza Maven apenas para padronizar a compilação. Não há dependências externas de execução.

Na raiz do repositório:
```bash
mvn clean test
```

Também há uma verificação automática de compilação pelo GitHub Actions a cada push na branch de desenvolvimento.

## Evidências e roteiro de validação
As capturas de tela devem ser produzidas durante a execução real do programa pelos integrantes e inseridas nesta documentação. Não foram incluídas imagens fictícias.

1. Inicialização e exibição do tabuleiro.
2. Cadastro e ordem dos jogadores (quando o menu de cadastro estiver integrado).
3. Lançamento dos dados e movimentação.
4. Compra de clube e cobrança de taxa de mando.
5. Pagamento de folha salarial e prêmio por títulos.
6. Compra e resolução de cartas.
7. Venda forçada de clube e eliminação por falência.
8. Histórico limitado às últimas dez jogadas.
9. Relatório e classificação final.

Para cada evidência, incluir: número da figura, descrição do cenário, resultado observado e breve relação com a regra do enunciado.

## Declaração de uso de IA
Ferramentas de inteligência artificial foram utilizadas como apoio para estudar estruturas de dados, revisar implementações, investigar erros e organizar documentação. Os integrantes devem revisar, compreender e validar todo o código antes da entrega.

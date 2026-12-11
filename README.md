# Conversão para Wrapper

Atividade de Java: um programa de terminal que lê um número inteiro, guarda o valor em uma variável primitiva (`int`), converte para o tipo wrapper correspondente (`Integer`) e mostra o valor no console em cada etapa.

**Autora:** Clarisse Montenegro

## O conceito

Em Java, cada tipo primitivo tem uma classe correspondente, chamada **wrapper** (embrulho). O primitivo guarda só o valor; o wrapper guarda o mesmo valor dentro de um objeto, que pode ser usado em coleções (`List<Integer>`), receber `null` e oferecer métodos.

| Primitivo | Wrapper |
|---|---|
| `byte` | `Byte` |
| `short` | `Short` |
| `int` | `Integer` |
| `long` | `Long` |
| `float` | `Float` |
| `double` | `Double` |
| `char` | `Character` |
| `boolean` | `Boolean` |

A passagem entre os dois tipos tem nome próprio:

| Conversão | Sentido | Como o programa faz | Forma automática equivalente |
|---|---|---|---|
| **Boxing** | `int` → `Integer` | `Integer.valueOf(numeroPrimitivo)` | `Integer numeroWrapper = numeroPrimitivo;` |
| **Unboxing** | `Integer` → `int` | `numeroWrapper.intValue()` | `int numeroDeVolta = numeroWrapper;` |

O programa escreve as duas conversões de forma explícita, para deixar visível o que o compilador faz sozinho no autoboxing. Não é um casting no sentido estrito, como `(int) 3.7`: o valor não muda, só passa a ser guardado em um objeto e depois volta a ser primitivo.

## O que o programa faz

1. Pede um número inteiro e guarda na variável primitiva `int numeroPrimitivo`.
2. Converte o valor para `Integer` com `Integer.valueOf` (boxing) e mostra o tipo do objeto, obtido em tempo de execução com `getClass()`.
3. Converte o `Integer` de volta para `int` com `intValue()` (unboxing) e mostra o resultado.

O valor exibido é o mesmo nas três linhas: a conversão muda o tipo, não o número.

## Ambiente

| Item | Versão validada |
|---|---|
| Java (JDK) | 21.0.13 |

O programa usa só a biblioteca padrão do Java. Não há dependências para instalar.

## Instalação

```powershell
git clone https://github.com/MontenegroEngComp/Tarefa_Wrapper.git
cd Tarefa_Wrapper
```

## Execução

Na raiz do projeto, compile e execute:

```powershell
javac -d out src/ConversaoWrapper.java
java -cp out ConversaoWrapper
```

O primeiro comando gera o arquivo compilado na pasta `out/`, que fica fora do Git. O segundo inicia o programa.

## Exemplo de entrada e saída

Entrada válida:

```text
Digite um número inteiro: 42
Tipo primitivo (int): 42
Tipo wrapper (Integer): 42
De volta ao primitivo (int): 42
```

Entrada com valores recusados:

```text
Digite um número inteiro: abc
Valor inválido. Digite um número inteiro, como 42 ou -7.
Digite um número inteiro: 3,5
Valor inválido. Digite um número inteiro, como 42 ou -7.
Digite um número inteiro: 99999999999
O número deve estar entre -2147483648 e 2147483647, o limite do int.
Digite um número inteiro: -7
Tipo primitivo (int): -7
Tipo wrapper (Integer): -7
De volta ao primitivo (int): -7
```

## Erros tratados

Em todos os casos o programa mostra uma mensagem compreensível, sem exibir a exceção do Java.

| Situação | Mensagem | O que acontece |
|---|---|---|
| Texto, número decimal ou entrada vazia | `Valor inválido. Digite um número inteiro, como 42 ou -7.` | O número é pedido de novo |
| Inteiro fora do limite do `int` | `O número deve estar entre -2147483648 e 2147483647, o limite do int.` | O número é pedido de novo |
| Entrada encerrada sem número (`Ctrl + Z` no Windows, `Ctrl + D` no Linux ou macOS) | `A entrada foi encerrada antes de um número ser informado. Nenhuma conversão foi feita.` | O programa termina sem converter |

## Testes

O programa pode ser testado sem digitar, enviando o número pela entrada padrão.

No PowerShell:

```powershell
'42' | java -cp out ConversaoWrapper
```

No Linux, no macOS ou no Git Bash:

```bash
printf '42\n' | java -cp out ConversaoWrapper
```

Cenários verificados:

| Entrada | Resultado esperado |
|---|---|
| `42` | `42` nas três linhas |
| `+15` | `15` nas três linhas |
| `2147483647` | Maior valor do `int`, convertido sem perda |
| `-2147483648` | Menor valor do `int`, convertido sem perda |
| `abc`, vazio, `3,5`, `99999999999`, depois `+15` | Quatro recusas e a conversão de `15` |
| Entrada encerrada sem número | Mensagem de entrada encerrada, sem conversão |

## Organização do código

Todo o código está em [src/ConversaoWrapper.java](src/ConversaoWrapper.java).

| Responsabilidade | Onde fica |
|---|---|
| Leitura e validação do número | `lerInteiro` |
| Variável primitiva | `int numeroPrimitivo` em `main` |
| Boxing (`int` → `Integer`) | `Integer.valueOf` em `main` |
| Unboxing (`Integer` → `int`) | `intValue` em `main` |

## Limites do projeto

- Demonstra a conversão de um único par: `int` e `Integer`. Os outros pares da tabela funcionam do mesmo jeito, com `Double.valueOf`, `doubleValue()` e equivalentes.
- Aceita só números inteiros. Para valores com casas decimais, o par seria `double` e `Double`.
- É um programa de terminal. Não há interface gráfica nem gravação dos resultados.

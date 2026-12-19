# ATAD 2026/27 · Laboratório 11 — Fila com prioridade e uso de `Map`

| | |
|---|---|
| **Unidade curricular** | Algoritmos e Tipos Abstratos de Dados |
| **Semana** | 13 (aplica a matéria da semana 12) |
| **Duração** | 1 h 45 min |
| **Meio** | IntelliJ IDEA, Maven, JDK 21 |
| **Conteúdo de suporte** | Tópicos 37 (fila com prioridade — especificação) e 38 (dicionário e ADT `Map`) |
| **Trabalho** | Individual ou em grupo de 2 (à escolha dos estudantes) |

---

## 1. Implementar uma variante de fila e usar `Map`

Neste laboratório juntam-se duas coisas:

- **implementar** um ADT novo — a **fila com prioridade** (`PriorityQueue`) — a partir de uma especificação local (`PriorityQueue.java`), com manipulação direta de um array, como no Laboratório 9;
- **usar** a biblioteca da UC como **cliente** — o contrato `Map` (e a `List`) com as implementações fornecidas (`MapArrayList`, `ListArrayList`), como no Laboratório 8.

O `PriorityQueue` não faz parte da biblioteca `adt` (só tem `Stack`, `Queue`, `List` e `Map`); no bloco 8 foi apresentado como ADT adicional e de consolidação. Por isso o contrato é local; a biblioteca entra no `pom.xml` como dependência para o `Map` e a `List`.

> [!IMPORTANT]
> **A semântica da fila define-se por `compareTo`, não por «prioridade alta».** `dequeue()`/`peek()` devolvem sempre o elemento **menor na ordem natural**: `e` tal que `e.compareTo(x) <= 0` para todos os `x` na fila. É a convenção da `java.util.PriorityQueue`. Uma entidade em que «maior prioridade» deve sair primeiro **expressa-o no seu `compareTo`** (ordenando por prioridade decrescente) — é o que `Tarefa` faz.

O tipo `E extends Comparable<E>` é um parâmetro de tipo limitado — já usado no bloco 4 (`Comparable`) e na extensão do Laboratório 8 (`<T extends Comparable<T>>` em `ProgramaOrdenacao`).

> [!NOTE]
> Neste laboratório há testes unitários para o **contrato** da `PriorityQueue`: são a especificação executável e não se alteram. Os métodos do `ProgramaTarefas` são código de **cliente** e validam-se manualmente com a saída esperada (como no Laboratório 8).

### Quando um teste falha

1. Lê o nome **e a linha** da falha: o nome descreve o cenário, não a operação culpada; o `assertEquals` mostra o esperado e o obtido, e a linha do teste indica qual operação devolveu o valor errado (no IntelliJ, expande `PriorityQueueArrayTest > PriorityQueueContractTest.nomeDoTeste:linha`).
2. Corre só esse teste (ícone ▶ ao lado do método, ou `mvn test -Dtest=PriorityQueueArrayTest#nomeDoTeste`).
3. Isola a operação suspeita com um caso mínimo — um traço no papel com 2 ou 3 elementos, ou um `main` de rascunho; não alteres os testes fornecidos.
4. Corrige a operação, nunca o teste.

### Objetivos

No final deste laboratório deves ser capaz de:

1. Implementar uma fila com prioridade sobre um array, mantendo a ordem natural dos elementos;
2. Explicar a diferença entre «prioridade alta» e a ordem imposta por `compareTo`;
3. Implementar o desempate FIFO dos elementos que comparam igual;
4. Justificar os custos das operações e o papel de `ensureCapacity`/`shrink`;
5. Usar `Map` e `List` apenas pelo contrato, sem iteradores;
6. Aplicar `Comparable` a uma entidade (`Tarefa`).

---

## 2. O que é fornecido

| Ficheiro | Estado |
| --- | --- |
| `pom.xml` | projeto Maven com a biblioteca da UC (`com.brunomnsilva:adt:1.0.0`) e JUnit 5; não alterar |
| `PriorityQueue.java` | contrato local; especificação nova; não alterar |
| `PriorityQueueArray.java` | esqueleto: campos, construtor, `ensureCapacity`, `shrink` e `toString` dados |
| `Tarefa.java` | entidade que implementa `Comparable<Tarefa>` (prioridade decrescente); não alterar |
| `ProgramaTarefas.java` | programa com `main` dado e **três métodos a completar** |
| `PriorityQueueContractTest.java`, `PriorityQueueArrayTest.java` | testes de contrato da `PriorityQueue` (15); não alterar |

```text
atad-lab11/
├── pom.xml
└── src/
    ├── main/java/pt/estsetubal/atad/lab11/
    │   ├── PriorityQueue.java
    │   ├── PriorityQueueArray.java
    │   ├── Tarefa.java
    │   └── ProgramaTarefas.java
    └── test/java/pt/estsetubal/atad/lab11/
        ├── PriorityQueueContractTest.java
        └── PriorityQueueArrayTest.java
```

`ensureCapacity` (dobra quando cheio), `shrink` (metade quando ≤ 25%, piso `INITIAL_CAPACITY`, como no Laboratório 9) e `toString` (elementos pela ordem de remoção) já estão implementados.

---

## 3. Plano da sessão

| Parte | Tarefa | Tempo |
| :---: | --- | :---: |
| 1 | Abrir o projeto, correr os testes e ler os contratos | 5 min |
| 2 | `PriorityQueueArray`: inserção ordenada com `Comparable` e operações | 45 min |
| 3 | `ProgramaTarefas`: uso de `Map` e da fila com prioridade | 35 min |
| 4 | Fecho, revisão de `notas.md` e checklist | 20 min |

---

## 4. Parte 1 — Abrir o projeto (5 min)

1. Na página do repositório (Moodle ou GitHub), copia o URL do projeto;
2. `File` → `New` → `Project from Version Control…`;
3. Abre o `pom.xml` como projeto Maven e confirma o **JDK 21**;
4. Cria o ficheiro `notas.md` na raiz do projeto;
5. Corre os testes (`mvn test`, ou cada classe de teste pelo ícone ▶ ao lado do nome, na margem do editor).

> [!NOTE]
> **Estado inicial:** os testes falham com `UnsupportedOperationException` — é o esperado, os métodos estão por implementar. O `ProgramaTarefas` também falha até os métodos estarem completos: corre-o na Parte 3.

---

## 5. Parte 2 — `PriorityQueueArray` (45 min)

A ordem sugerida é: implementar primeiro as operações simples, perceber o `enqueue` através do pseudo-código e do traço, e só no fim o implementar. Escreve as respostas e os traços em `notas.md` à medida que avanças.

### Representação e invariante (dados)

O array está em ordem natural **não crescente**:

```text
elements[0] >= elements[1] >= ... >= elements[size - 1]
```

- o próximo a sair é `elements[size - 1]` (o **mínimo** segundo `compareTo`);
- entre elementos que comparam igual, o **mais antigo** está mais perto do fim do array (para sair primeiro — FIFO);
- `elements[size] .. elements[length - 1]` são `null`;
- o array nunca é exposto ao cliente; `size` é o número de elementos.

### Requisitos do contrato (dados)

- `dequeue()` e `peek()` devolvem o elemento **menor segundo a ordem natural** (`compareTo`); empates (`compareTo == 0`) em **FIFO** (o mais antigo sai primeiro);
- `enqueue(element)`: `null` → `IllegalArgumentException`; duplicados são permitidos;
- `dequeue()`/`peek()` numa fila vazia → `NoSuchElementException`;
- `toString()` mostra os elementos pela ordem de remoção (dado).

### 1. Implementar as operações simples

Implementa `dequeue`, `peek`, `size`, `isEmpty` e `clear` consultando apenas a representação, o invariante e os requisitos:

- `dequeue`: se vazio, `NoSuchElementException`; lê `elements[size - 1]`, anula o slot, `size--`, chama `shrink()`;
- `peek`: lê `elements[size - 1]` (com a verificação de vazio);
- `size`, `isEmpty`: o campo `size`;
- `clear`: anula os `size` slots, `size = 0`, `shrink()`.

### 2. `enqueue`: pseudo-código e traço

O `enqueue` tem de inserir o elemento mantendo o array em ordem não crescente e o **FIFO nos empates**. Pseudo-código:

```text
enqueue(element):
    // pré-condição: element != null
    // o array elements[0..size-1] está em ordem natural não crescente
    ensureCapacity()
    j ← size - 1
    enquanto j ≥ 0 e element.compareTo(elements[j]) ≥ 0:
        elements[j + 1] ← elements[j]       // desloca uma posição para a direita
        j ← j - 1
    elements[j + 1] ← element
    size ← size + 1
```

Faz o **traço** do algoritmo para as quatro situações seguintes (preenche as tabelas em `notas.md`).

**Situação 1 — inserção normal (exemplo preenchido).** `elements = [9, 5, 2]`, `size = 3`, `enqueue(4)`.

| passo |   j   | elements[j] | compareTo            | ação                          | elements (após o passo) | size  |
| :---: | :---: | :---------: | -------------------- | ----------------------------- | ----------------------- | :---: |
|   1   |   2   |      2      | `4.compareTo(2) > 0` | `elements[3] ← 2`; `j ← 1`    | `[9, 5, 2, 2]`          |   3   |
|   2   |   1   |      5      | `4.compareTo(5) < 0` | pára o ciclo                  | `[9, 5, 2, 2]`          |   3   |
|   3   |   —   |      —      | —                    | `elements[2] ← 4`; `size ← 4` | `[9, 5, 4, 2]`          |   4   |

**Situação 2 — empate FIFO.** `elements = [9, 5b, 5a, 2]`, `size = 4`, onde `5a` foi enfileirado **antes** de `5b` (`5a` está mais perto do fim), `enqueue(5c)`.

| passo |   j   | elements[j] | compareTo | ação | elements (após o passo) | size  |
| :---: | :---: | :---------: | --------- | ---- | ----------------------- | :---: |
|       |       |             |           |      |                         |       |
|       |       |             |           |      |                         |       |
|       |       |             |           |      |                         |       |
|       |       |             |           |      |                         |       |
|       |       |             |           |      |                         |       |

**Situação 3.** `elements = [9, 5, 2]`, `size = 3`, `enqueue(1)`.

| passo |   j   | elements[j] | compareTo | ação | elements (após o passo) | size  |
| :---: | :---: | :---------: | --------- | ---- | ----------------------- | :---: |
|       |       |             |           |      |                         |       |
|       |       |             |           |      |                         |       |

**Situação 4.** `elements = [9, 5, 2]`, `size = 3`, `enqueue(12)`.

| passo |   j   | elements[j] | compareTo | ação | elements (após o passo) | size  |
| :---: | :---: | :---------: | --------- | ---- | ----------------------- | :---: |
|       |       |             |           |      |                         |       |
|       |       |             |           |      |                         |       |
|       |       |             |           |      |                         |       |
|       |       |             |           |      |                         |       |
|       |       |             |           |      |                         |       |

### 3. Implementar `enqueue`

Depois de preencheres os traços, implementa o `enqueue` seguindo o pseudo-código (validação de `null`, `ensureCapacity()`, ciclo com `compareTo >= 0`, escrita em `j + 1`, `size++`).

### Perguntas (para `notas.md`)

**a)** O `dequeue()` devolve o elemento «menor». Porque é que uma tarefa com **maior prioridade** sai primeiro? O que teria de mudar se `Tarefa.compareTo` comparasse a prioridade por ordem crescente?

**b)** No traço da situação 2, o que mudaria se a condição fosse `compareTo > 0` em vez de `compareTo >= 0`? Que ordem de saída teriam os três `5`?

**c)** Na situação 3, quantas comparações e quantos deslocamentos são feitos? E na situação 4? Qual é o custo de `enqueue` em cada caso? Qual é o pior caso?

**d)** Qual é o custo de `dequeue`? Porque é que é O(1) **amortizado**?

**e)** Porque é que o `toString` percorre o array de trás para a frente?

> [!NOTE]
> **Checkpoint:** no fim da parte, corre `PriorityQueueArrayTest` no IntelliJ (ou `mvn test -Dtest=PriorityQueueArrayTest`) — verde (15 testes).

---

## 6. Parte 3 — `ProgramaTarefas`: uso de `Map` (35 min)

O `ProgramaTarefas` recebe uma lista de tarefas (dada no `main`) e usa:

- a **`PriorityQueueArray`** que implementaste, para atender as tarefas por prioridade;
- o **`Map`** da biblioteca (contrato `Map`, implementação `MapArrayList`), para **contar** as tarefas por prioridade:
  - `contarPorPrioridade`: percorre a lista com `size()`/`get(i)` (a `List` da UC não tem iterador) e atualiza a contagem com `containsKey`, `get` e `put`;
  - `resumo`: percorre as chaves com `keys()`, `size()` e `get(i)` e obtém cada contagem com `get(chave)`.

### Métodos a completar

- **`atender(List<Tarefa> tarefas)`**: cria uma `PriorityQueue<Tarefa>` (`new PriorityQueueArray<>()`), enfileira todas as tarefas e retira-as com `dequeue()` até esvaziar, devolvendo as descrições separadas por `", "`;
- **`contarPorPrioridade(List<Tarefa> tarefas)`**: devolve um `Map<Integer, Integer>` com o número de tarefas por prioridade;
- **`resumo(Map<Integer, Integer> contagem)`**: devolve `prioridade 5: 2; prioridade 2: 2; prioridade 1: 1`.

### Saída esperada

```text
== Ordem de atendimento ==
login, consulta, backup, email, relatório

== Tarefas por prioridade ==
prioridade 5: 2; prioridade 2: 2; prioridade 1: 1
```

Repara que `login` sai antes de `consulta` (ambas prioridade 5) e `backup` antes de `email` (ambas prioridade 2): é o **FIFO nos empates**. A saída está também no comentário do topo de `ProgramaTarefas.java`.

:warning: **A ordem das entradas da última linha (`resumo`) pode variar.** O método percorre `keys()` e a ordem de `keys()` **não faz parte do contrato `Map`** — depende da implementação. Com o `MapArrayList` usado no `main`, a ordem é a de inserção (`5`, `2`, `1`); com outra implementação, por exemplo a `MapHashTable` da biblioteca, as contagens são as mesmas mas as prioridades podem aparecer noutra ordem. O que não pode variar são os pares `prioridade: contagem`.

### Perguntas (para `notas.md`)

**a)** O `MapArrayList` devolve as chaves pela ordem de inserção. Essa ordem faz parte do contrato `Map`? O que mudaria se fosse usada a `MapHashTable` da biblioteca?

**b)** Que operações do contrato `Map` usaste? E do contrato `List`?

**c)** O `main` cria a lista com `new ListArrayList<>()`. Qual é o custo de `get(i)` nessa implementação (Laboratório 9)? O contrato `List` promete esse custo?

> [!NOTE]
> **Checkpoint:** a saída do programa coincide com a do comentário no topo do ficheiro (com `MapArrayList`; noutra implementação de `Map`, a ordem das entradas de `resumo` pode variar).

---

## 7. Parte 4 — Fecho, revisão de `notas.md` e checklist (20 min)

1. Corre `mvn test`: `PriorityQueueArrayTest` tem de ficar verde (15 testes);
2. Corre o `ProgramaTarefas` e confirma a saída esperada;
3. Revê o `notas.md` — as respostas foram preenchidas nas Partes 2 e 3;
4. Confirma o checklist seguinte.

### Checklist

- [ ] `PriorityQueueArrayTest` verde (15 testes);
- [ ] sei explicar a semântica «mínimo segundo `compareTo`» e porque é que `Tarefa.compareTo` ordena por prioridade decrescente;
- [ ] sei explicar porque é que o ciclo de `enqueue` usa `>= 0` (FIFO nos empates);
- [ ] sei justificar os custos de `enqueue`, `dequeue`, `peek`, `clear` e o espaço O(n);
- [ ] sei usar `Map` como cliente (`put`, `get`, `containsKey`, `keys`, `size`, `get`);
- [ ] sei percorrer a `List` da UC sem iteradores (`size()`/`get(i)`).

---

## 8. Erros comuns

| Erro | Efeito | Como detetar |
| --- | --- | --- |
| confundir «menor» com «prioridade baixa» | sai o elemento errado | ler `Tarefa.compareTo` e o contrato |
| usar `compareTo > 0` no ciclo de `enqueue` | empates em LIFO | teste `tiesAreRemovedInFifoOrder` |
| deslocar para o lado errado ou esquecer deslocar | perde elementos | traço com 3 elementos |
| não validar `null` | viola o contrato | teste `nullElementIsRejected` |
| não lançar `NoSuchElementException` | contrato violado | testes de fila vazia |
| não chamar `ensureCapacity()` | `ArrayIndexOutOfBoundsException` | teste `handlesManyElements` |
| não chamar `shrink()` em `dequeue`/`clear` | capacidade cresce sem retorno | inspecionar `elements.length` |
| não anular o slot removido | referência pendente | inspecionar slots |
| `toString` na ordem errada | representação canónica errada | teste `toStringUsesRemovalOrder` |
| usar `for-each` ou `contains` na `List` da UC | não compila | corrigir para `size()`/`get(i)` |

---

## 9. Referências

- Deck 8 — *Contratos e Coleções* (ADTs adicionais e de consolidação; uso de `Map`).
- Deck 9 — *Arrays e Estruturas Semi-Estáticas* (array list, `ensureCapacity`/`shrink`, custos).
- Deck 11 — *Map e Tabelas de Dispersão* (`MapArrayList` e custos do `Map`).
- Laboratório 8 — uso de `Map`/`List` pelo contrato e extensão com `<T extends Comparable<T>>`.
- Bloco 4 — `Comparable` e ordem natural.
- `PriorityQueue.java`, `Tarefa.java` — especificação deste projeto.

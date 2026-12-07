# Estruturas de Dados

Repositório dedicado à implementação e estudo de estruturas de dados clássicas, análise de complexidade (Big O) e resolução de problemas fundamentais da computação.

## Sumário

- [Sobre o Projeto](#sobre-o-projeto)
- [Estruturas Implementadas](#estruturas-implementadas)
- [Complexidade de Tempo e Espaço](#complexidade-de-tempo-e-espaço)

## Sobre o Projeto

Este repositório reúne implementações didáticas e testadas de estruturas de dados, com foco em clareza de código, boas práticas e entendimento prático de como os dados são organizados e manipulados na memória.

- **Linguagem principal:** `Java`
- **Testes:** `JUnit`

## Estruturas Implementadas

-  Array Dinâmico / Lista Sequencial
-  Lista Ligada (Simples e Duplamente Ligada)
-  Pilha (Stack)
-  Fila (Queue e Deque)
-  Árvore Binária de Busca (BST) e AVL
-  Heap (Min-Heap / Max-Heap)

## Complexidade de Tempo e Espaço

| Estrutura | Acesso | Busca | Inserção | Remoção | Espaço |
| :--- | :---: | :---: | :---: | :---: | :---: |
| Array Dinâmico | O(1) | O(n) | O(1) amortizado | O(n) | O(n) |
| Lista Ligada | O(n) | O(n) | O(1)* | O(1)* | O(n) |
| Pilha | O(n) | O(n) | O(1) | O(1) | O(n) |
| Fila | O(n) | O(n) | O(1) | O(1) | O(n) |
| Árvore Binária de Busca (média) | \(O(\log n)\) | \(O(\log n)\) | \(O(\log n)\) | \(O(\log n)\) | O(n) |

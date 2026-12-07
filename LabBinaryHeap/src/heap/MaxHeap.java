package heap;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Implementação de uma Max Heap Binária baseada em vetor com indexação
 * iniciada em zero (0-based).
 *
 * Em uma Max Heap, o valor de cada nó é sempre maior ou igual aos valores
 * de seus filhos, garantindo que o maior elemento da estrutura permaneça
 * na raiz (índice 0).
 */
public class MaxHeap implements Heap_IF {

	/** Vetor interno: guarda a árvore binária completa nível a nível. */
	private int[] vetor;

	/** Quantidade de posições válidas do vetor (de 0 até tamanho - 1). */
	private int tamanho;

	/**
	 * Constrói uma Max Heap vazia com a capacidade inicial especificada.
	 *
	 * @param capacidade tamanho inicial do vetor interno da heap.
	 */
	public MaxHeap(int capacidade) {
		// Uma capacidade negativa não faz sentido para um vetor.
		if (capacidade < 0) {
			throw new IllegalArgumentException("Capacidade negativa: " + capacidade);
		}
		// Reserva o espaço, mas a heap começa sem nenhum elemento válido.
		vetor = new int[capacidade];
		tamanho = 0;
	}

	/**
	 * Constrói uma Max Heap a partir dos elementos do array fornecido.
	 *
	 * @param array vetor de inteiros que irá compor a heap.
	 */
	public MaxHeap(int[] array) {
		// Reaproveita buildMaxHeap, que copia o array (o original não é
		// alterado) e organiza a cópia como Max Heap em O(n).
		buildMaxHeap(array);
	}

	/**
	 * Retorna o maior elemento da Max Heap (raiz) sem removê-lo.
	 *
	 * Complexidade esperada: O(1).
	 *
	 * @return o maior valor armazenado na heap.
	 */
	@Override
	public int peek() {
		// Pela propriedade de Max Heap, o maior elemento está sempre na raiz
		// (índice 0), então basta consultá-lo, sem alterar a estrutura.
		// Heap vazia não tem máximo: lança exceção em vez de devolver um
		// número que poderia ser confundido com um elemento real.
		if (isEmpty()) {
			throw new NoSuchElementException("Heap vazia");
		}
		return vetor[0];
	}

	/**
	 * Verifica se a heap não possui nenhum elemento armazenado.
	 *
	 * Complexidade esperada: O(1).
	 *
	 * @return true se a heap estiver vazia; false caso contrário.
	 */
	@Override
	public boolean isEmpty() {
		// O que define se há elementos é o contador tamanho, e não o
		// comprimento do vetor, que pode ter posições livres.
		return tamanho == 0;
	}

	/**
	 * Retorna o índice do filho à esquerda do nó localizado na posição i.
	 *
	 * Complexidade esperada: O(1).
	 *
	 * @param i índice do nó pai.
	 * @return índice do filho à esquerda.
	 */
	@Override
	public int left(int i) {
		// Com indexação 0-based, o filho esquerdo do nó i fica em 2i + 1.
		// É apenas um cálculo: o índice pode estar além do tamanho da heap,
		// o que significa que esse filho não existe.
		return 2 * i + 1;
	}

	/**
	 * Retorna o índice do filho à direita do nó localizado na posição i.
	 *
	 * Complexidade esperada: O(1).
	 *
	 * @param i índice do nó pai.
	 * @return índice do filho à direita.
	 */
	@Override
	public int right(int i) {
		// O filho direito fica logo após o esquerdo, em 2i + 2. Também pode
		// ultrapassar o tamanho da heap quando o filho não existe.
		return 2 * i + 2;
	}

	/**
	 * Retorna o índice do nó pai do elemento localizado na posição i.
	 *
	 * Complexidade esperada: O(1).
	 *
	 * @param i índice do nó filho.
	 * @return índice do nó pai.
	 */
	@Override
	public int parent(int i) {
		// O pai do nó i fica em (i - 1) / 2, usando divisão inteira. Serve para
		// os dois filhos: os índices 3 e 4, por exemplo, têm pai 1.
		// A raiz não tem pai; para i = 0 a divisão inteira do Java resulta em 0.
		return (i - 1) / 2;
	}

	/**
	 * Insere um novo valor na Max Heap, preservando a propriedade da estrutura.
	 * Caso o vetor interno atinja sua capacidade máxima, ele deve ser redimensionado.
	 *
	 * Complexidade esperada: O(log n) no pior caso.
	 *
	 * @param valor inteiro a ser inserido na heap.
	 */
	@Override
	public void insert(int valor) {
		// 1) Se o vetor está cheio, cria um com o dobro do tamanho e copia os
		// elementos. O Math.max cobre o caso de capacidade zero. O
		// redimensionamento custa O(n), mas é raro: o custo amortizado é O(1).
		if (tamanho == vetor.length) {
			vetor = Arrays.copyOf(vetor, Math.max(1, 2 * vetor.length));
		}

		// 2) Coloca o valor na primeira posição livre, o que mantém a árvore
		// completa.
		int i = tamanho;
		vetor[i] = valor;
		tamanho++;

		// 3) "Sobe" o elemento: enquanto não for a raiz e for maior que o pai,
		// troca os dois. A altura da árvore é log n, logo são O(log n) trocas.
		while (i > 0 && vetor[i] > vetor[parent(i)]) {
			trocar(i, parent(i));
			i = parent(i);
		}
	}

	/**
	 * Remove e retorna o maior elemento da Max Heap (raiz), reorganizando a
	 * estrutura para manter a propriedade de Max Heap.
	 *
	 * Complexidade esperada: O(log n) no pior caso.
	 *
	 * @return o maior elemento removido da raiz.
	 */
	@Override
	public int extractMax() {
		// 1) Guarda a raiz, que é o maior (peek já trata a heap vazia).
		int maximo = peek();

		// 2) Move o último elemento para a raiz e reduz o tamanho, o que
		// mantém a árvore completa.
		tamanho--;
		vetor[0] = vetor[tamanho];

		// 3) A nova raiz pode ser menor que os filhos; maxHeapify a faz
		// "descer" até a posição correta.
		maxHeapify(0);
		return maximo;
	}

	/**
	 * Ordena os elementos do array informado em ordem crescente utilizando o
	 * algoritmo Heapsort.
	 *
	 * Complexidade esperada: O(n log n) em todos os casos.
	 *
	 * @param array vetor de inteiros a ser ordenado.
	 * @return array contendo os elementos ordenados em ordem crescente.
	 */
	@Override
	public int[] heapsort(int[] array) {
		// 1) Monta uma heap auxiliar com uma cópia do array, em O(n). Assim,
		// nem o array recebido nem o conteúdo desta heap são modificados.
		MaxHeap auxiliar = new MaxHeap(array);

		// 2) Repetidamente, troca o maior (raiz) com o último elemento da heap,
		// reduz a heap em uma posição e restaura a propriedade na raiz. Os
		// maiores vão se acumulando, já ordenados, no final do vetor.
		// São n - 1 iterações de O(log n): total O(n log n).
		for (int fim = auxiliar.tamanho - 1; fim > 0; fim--) {
			auxiliar.trocar(0, fim);
			auxiliar.tamanho--;
			auxiliar.maxHeapify(0);
		}

		// 3) O vetor auxiliar tem exatamente o tamanho da entrada e está em
		// ordem crescente.
		return auxiliar.vetor;
	}

	/**
	 * Constrói uma Max Heap a partir de um array arbitrário, substituindo o
	 * conteúdo anterior da heap.
	 *
	 * Complexidade esperada: O(n).
	 *
	 * @param array vetor de inteiros usado para construir a Max Heap.
	 */
	@Override
	public void buildMaxHeap(int[] array) {
		// 1) Substitui o conteúdo anterior por uma cópia do array.
		vetor = Arrays.copyOf(array, array.length);
		tamanho = array.length;

		// 2) As folhas já são heaps válidas. Então aplica maxHeapify do último
		// nó interno (tamanho / 2 - 1) até a raiz, de baixo para cima, para que
		// as subárvores de cada nó já estejam corretas quando ele for tratado.
		// Como a maioria dos nós está perto das folhas, o custo total é O(n).
		for (int i = tamanho / 2 - 1; i >= 0; i--) {
			maxHeapify(i);
		}
	}

	/**
	 * Retorna um array contendo apenas os elementos válidos atualmente
	 * armazenados na heap, na ordem por níveis em que ocupam o vetor interno.
	 *
	 * Complexidade esperada: O(n).
	 *
	 * @return array contendo somente os elementos válidos da heap.
	 */
	@Override
	public int[] toArray() {
		// Devolve uma cópia apenas das posições válidas, na ordem por níveis.
		// Por ser cópia, alterar o resultado não corrompe a heap.
		return Arrays.copyOf(vetor, tamanho);
	}

	/**
	 * Restaura a propriedade de Max Heap na subárvore enraizada no índice i,
	 * assumindo que suas subárvores esquerda e direita já são Max Heaps válidas.
	 *
	 * Complexidade esperada: O(log n) no pior caso.
	 *
	 * @param i índice da raiz da subárvore a ser ajustada.
	 */
	private void maxHeapify(int i) {
		// 1) Supõe que o maior entre o nó e seus filhos é o próprio nó.
		int maior = i;
		int esquerda = left(i);
		int direita = right(i);

		// 2) Compara com cada filho, só se ele existir (índice < tamanho).
		if (esquerda < tamanho && vetor[esquerda] > vetor[maior]) {
			maior = esquerda;
		}
		if (direita < tamanho && vetor[direita] > vetor[maior]) {
			maior = direita;
		}

		// 3) Se algum filho for maior, troca e repete na subárvore dele. Caso
		// contrário, a propriedade está restaurada e a recursão termina.
		// No pior caso desce toda a altura da árvore: O(log n).
		if (maior != i) {
			trocar(i, maior);
			maxHeapify(maior);
		}
	}

	/**
	 * Troca de lugar os elementos de duas posições do vetor interno.
	 *
	 * Complexidade: O(1).
	 */
	private void trocar(int i, int j) {
		// Uma variável temporária preserva o primeiro valor durante a troca.
		int temporario = vetor[i];
		vetor[i] = vetor[j];
		vetor[j] = temporario;
	}
}
package pilha_fila;

/**
 * Pilha (LIFO) com capacidade máxima, implementada com nós encadeados.
 * Mantém um apontador "top" para o nó do topo; cada nó aponta para o nó
 * abaixo dele. Push e pop acontecem sempre no topo, em tempo O(1).
 */
public class Stack implements Stack_IF {

	// Apontador para o nó do topo da pilha (null quando a pilha está vazia).
	private StackNode top;

	// Quantidade atual de elementos na pilha.
	private int size;

	// Capacidade máxima da pilha.
	private int maxSize;

	/**
	 * Construtor: cria uma pilha vazia com capacidade máxima max_size.
	 * Inicializa top = null (vazia), size = 0 e guarda a capacidade máxima.
	 */
	public Stack(int max_size) {
		this.maxSize = max_size;
		this.size = 0;
		this.top = null;
	}

	/**
	 * pop: remove e retorna o elemento do topo da pilha.
	 * Se a pilha estiver vazia, não há o que remover e retorna null.
	 * Caso contrário, guarda o valor do nó do topo, faz top apontar para o
	 * nó seguinte (o de baixo), decrementa size e devolve o valor guardado.
	 */
	@Override
	public Integer pop() {
		if (isEmpty()) {
			return null;
		}
		Integer value = top.getElement();
		top = top.getNext();
		size--;
		return value;
	}

	/**
	 * push: insere um novo elemento no topo da pilha.
	 * Se a pilha estiver cheia (size == maxSize), a operação é ignorada
	 * (a pilha não é alterada). Caso contrário, cria um novo nó, faz o seu
	 * next apontar para o topo atual, atualiza top para o novo nó e
	 * incrementa size.
	 */
	@Override
	public void push(Integer novoElemento) {
		if (isFull()) {
			return;
		}
		StackNode node = new StackNode(novoElemento);
		node.setNext(top);
		top = node;
		size++;
	}

	/**
	 * isEmpty: retorna true se a pilha não tem elementos (top == null,
	 * equivalente a size == 0) e false caso contrário.
	 */
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * isFull: retorna true se a quantidade de elementos atingiu a
	 * capacidade máxima da pilha (size >= maxSize) e false caso contrário.
	 */
	@Override
	public boolean isFull() {
		return size >= maxSize;
	}

	/**
	 * top: retorna o elemento do topo SEM removê-lo.
	 * Se a pilha estiver vazia retorna null; caso contrário devolve o valor
	 * do nó apontado por top. A pilha não é modificada.
	 */
	@Override
	public Integer top() {
		if (isEmpty()) {
			return null;
		}
		return top.getElement();
	}

	/**
	 * toArray: devolve um vetor com os elementos da pilha, SEM modificá-la.
	 * A ordem é do topo para o fundo (posição 0 = topo). Cria um vetor de
	 * tamanho size e percorre os nós a partir de top seguindo os apontadores
	 * next, copiando cada valor para a próxima posição. Pilha vazia gera um
	 * vetor de tamanho 0.
	 */
	@Override
	public Integer[] toArray() {
		Integer[] result = new Integer[size];
		StackNode current = top;
		int i = 0;
		while (current != null) {
			result[i++] = current.getElement();
			current = current.getNext();
		}
		return result;
	}
}


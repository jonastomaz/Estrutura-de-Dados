package pilha_fila;

public class Queue implements Queue_IF {

	// Apontador para o primeiro nó da fila (próximo a sair).
	private QueueNode head;

	// Apontador para o último nó da fila (último que entrou).
	private QueueNode tail;

	// Quantidade atual de elementos na fila.
	private int size;

	// Capacidade máxima da fila.
	private int m1axSize;

	/**
	 * Construtor: cria uma fila vazia com capacidade máxima max_size.
	 * Inicializa head = tail = null, size = 0 e guarda a capacidade máxima.
	 */
	public Queue(int max_size) {
		this.m1axSize = max_size;
		this.size = 0;
		this.head = null;
		this.tail = null;
	}

	/**
	 * enqueue: insere um novo elemento no final da fila.
	 * Se a fila estiver cheia (size == maxSize), a operação é ignorada.
	 * Caso contrário cria um novo nó (cujo next é null). Se a fila estava
	 * vazia, head e tail passam a apontar para o novo nó; senão, o next do
	 * antigo tail aponta para o novo nó e tail é atualizado para ele.
	 * Por fim incrementa size.
	 */
	@Override
	public void enqueue(Integer novoElemento) {
		if (isFull()) {
			return;
		}
		QueueNode node = new QueueNode(novoElemento);
		if (isEmpty()) {
			head = node;
			tail = node;
		} else {
			tail.setNext(node);
			tail = node;
		}
		size++;
	}

	/**
	 * dequeue: remove e retorna o elemento do início da fila.
	 * Se a fila estiver vazia retorna null. Caso contrário guarda o valor
	 * de head, avança head para o nó seguinte e decrementa size. Se a fila
	 * ficar vazia após a remoção (head == null), tail também é colocado em
	 * null para não manter referência a um nó removido.
	 */
	@Override
	public Integer dequeue() {
		if (isEmpty()) {
			return null;
		}
		Integer value = head.getElement();
		head = head.getNext();
		size--;
		if (head == null) {
			tail = null;
		}
		return value;
	}

	/**
	 * isEmpty: retorna true se a fila não possui elementos (size == 0) e
	 * false caso contrário.
	 */
	@Override
	public boolean isEmpty() {
		return size == 0;
	}

	/**
	 * isFull: retorna true se a quantidade de elementos atingiu a
	 * capacidade máxima da fila (size >= maxSize) e false caso contrário.
	 */
	@Override
	public boolean isFull() {
		return size >= m1axSize;
	}

	/**
	 * peek: retorna o elemento do início da fila SEM removê-lo.
	 * Se a fila estiver vazia retorna null; caso contrário devolve o valor
	 * do nó apontado por head. A fila não é modificada.
	 */
	@Override
	public Integer peek() {
		if (isEmpty()) {
			return null;
		}
		return head.getElement();
	}

	/**
	 * toArray: devolve um vetor com os elementos da fila, SEM modificá-la.
	 * A ordem é do início para o final (posição 0 = próximo a sair). Cria
	 * um vetor de tamanho size e percorre os nós a partir de head seguindo
	 * os apontadores next, copiando cada valor. Fila vazia gera um vetor de
	 * tamanho 0.
	 */
	@Override
	public Integer[] toArray() {
		Integer[] result = new Integer[size];
		QueueNode current = head;
		int i = 0;
		while (current != null) {
			result[i++] = current.getElement();
			current = current.getNext();
		}
		return result;
	}
}
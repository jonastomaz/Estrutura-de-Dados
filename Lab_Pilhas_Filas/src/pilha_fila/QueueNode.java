package pilha_fila;

/**
 * Nó da Fila (lista simplesmente encadeada).
 * Cada nó guarda um valor inteiro e uma referência (apontador) para o nó
 * que está logo atrás dele na fila. O último nó da fila aponta para null.
 */
public class QueueNode {

	// Valor armazenado neste nó.
	private Integer element;

	// Apontador para o próximo nó (o elemento imediatamente atrás na fila).
	private QueueNode next;

	/**
	 * Construtor: cria um nó com o valor informado e sem sucessor (next = null).
	 */
	public QueueNode(Integer element) {
		this.element = element;
		this.next = null;
	}

	/** Retorna o valor armazenado no nó. */
	public Integer getElement() {
		return element;
	}

	/** Altera o valor armazenado no nó. */
	public void setElement(Integer element) {
		this.element = element;
	}

	/** Retorna o apontador para o próximo nó (atrás na fila). */
	public QueueNode getNext() {
		return next;
	}

	/** Altera o apontador para o próximo nó. */
	public void setNext(QueueNode next) {
		this.next = next;
	}
}

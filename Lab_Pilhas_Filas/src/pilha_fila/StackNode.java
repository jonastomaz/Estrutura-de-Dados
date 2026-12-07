package pilha_fila;

/**
 * Nó da Pilha (lista simplesmente encadeada).
 * Cada nó guarda um valor inteiro e uma referência (apontador) para o nó
 * que está logo abaixo dele na pilha. O nó do fundo aponta para null.
 */
public class StackNode {

	// Valor armazenado neste nó.
	private Integer element;

	// Apontador para o próximo nó (o elemento imediatamente abaixo na pilha).
	private StackNode next;

	/**
	 * Construtor: cria um nó com o valor informado e sem sucessor (next = null).
	 */
	public StackNode(Integer element) {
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

	/** Retorna o apontador para o próximo nó (abaixo na pilha). */
	public StackNode getNext() {
		return next;
	}

	/** Altera o apontador para o próximo nó. */
	public void setNext(StackNode next) {
		this.next = next;
	}
}

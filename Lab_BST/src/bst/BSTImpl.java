package bst;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;

public class BSTImpl implements BST_IF {
	
	private Node root; //nó raiz
	
	public BSTImpl() { //Utiliza este construtor padrão

	}

	/**
	 * isEmpty: verifica se a árvore está vazia.
	 * Uma BST está vazia quando não possui raiz, ou seja, root == null.
	 * Custo: O(1).
	 */
	@Override
	public boolean isEmpty() {
		return this.root == null;
	}

	/**
	 * height: calcula a altura da árvore.
	 * Convenção: árvore vazia tem altura -1 e uma árvore com apenas a raiz
	 * tem altura 0 (altura = número de arestas do maior caminho da raiz até uma folha).
	 * Usa o método auxiliar recursivo height(Node), que retorna -1 para nó nulo e,
	 * caso contrário, 1 + max(altura da subárvore esquerda, altura da subárvore direita).
	 * Custo: O(n).
	 */
	@Override
	public int height() {
		return height(this.root);
	}

	// Auxiliar de height(): altura da subárvore enraizada em "node".
	// Caso base: nó nulo -> -1. Passo: 1 + maior altura entre os filhos.
	private int height(Node node) {
		if (node == null) {
			return -1;
		}
		return 1 + Math.max(height(node.getLeft()), height(node.getRight()));
	}

	/**
	 * search: busca um valor na árvore e retorna o nó que o contém.
	 * Começa na raiz e, a cada passo, compara o valor buscado com o valor do nó atual:
	 * se for igual, retorna o nó; se for menor, desce para o filho esquerdo;
	 * se for maior, desce para o filho direito. Se chegar a um apontador nulo,
	 * o valor não existe e o método retorna null (também retorna null se value for null).
	 * Custo: O(h), onde h é a altura da árvore.
	 */
	@Override
	public Node search(Integer value) {
		if (value == null) {
			return null;
		}
		Node current = this.root;
		while (current != null) {
			int cmp = value.compareTo(current.getValue());
			if (cmp == 0) {
				return current;
			} else if (cmp < 0) {
				current = current.getLeft();
			} else {
				current = current.getRight();
			}
		}
		return null;
	}

	/**
	 * insert: insere um valor na árvore, mantendo a propriedade da BST.
	 * Cria um novo nó e desce a partir da raiz (guardando o pai do nó atual)
	 * indo para a esquerda se o valor for menor e para a direita se for maior,
	 * até encontrar um apontador nulo. Ali o novo nó é ligado ao pai (setLeft ou
	 * setRight) e o pai do novo nó é definido com setParent. Se a árvore estiver
	 * vazia, o novo nó vira a raiz. Valores nulos e valores repetidos são ignorados
	 * (a árvore não armazena duplicatas).
	 * Custo: O(h).
	 */
	@Override
	public void insert(Integer value) {
		if (value == null) {
			return;
		}
		Node parent = null;
		Node current = this.root;
		while (current != null) {
			parent = current;
			int cmp = value.compareTo(current.getValue());
			if (cmp == 0) {
				return; // valor já existe: não insere duplicata
			} else if (cmp < 0) {
				current = current.getLeft();
			} else {
				current = current.getRight();
			}
		}
		Node newNode = new Node();
		newNode.setValue(value);
		newNode.setParent(parent);
		if (parent == null) {
			this.root = newNode; // árvore vazia
		} else if (value < parent.getValue()) {
			parent.setLeft(newNode);
		} else {
			parent.setRight(newNode);
		}
	}

	/**
	 * maximum: retorna o nó de maior valor da subárvore enraizada em "node".
	 * Em uma BST o maior valor está no nó mais à direita: basta seguir os filhos
	 * direitos até que o nó atual não tenha filho direito. Retorna null se node for null.
	 * Custo: O(h).
	 */
	@Override
	public Node maximum(Node node) {
		if (node == null) {
			return null;
		}
		while (node.getRight() != null) {
			node = node.getRight();
		}
		return node;
	}

	/**
	 * minimum: retorna o nó de menor valor da subárvore enraizada em "node".
	 * O menor valor está no nó mais à esquerda: segue-se os filhos esquerdos até
	 * que o nó atual não tenha filho esquerdo. Retorna null se node for null.
	 * Custo: O(h).
	 */
	@Override
	public Node minimum(Node node) {
		if (node == null) {
			return null;
		}
		while (node.getLeft() != null) {
			node = node.getLeft();
		}
		return node;
	}

	/**
	 * predecessor: retorna o nó com o maior valor menor que o valor de "node"
	 * (o anterior na ordem crescente), ou null se não existir.
	 * Caso 1: se o nó tem filho esquerdo, o predecessor é o máximo da subárvore esquerda.
	 * Caso 2: caso contrário, sobe pelos pais até encontrar um ancestral do qual
	 * o nó esteja na subárvore direita; esse ancestral é o predecessor. Se a subida
	 * chegar à raiz sem isso acontecer, o nó é o menor da árvore e retorna null.
	 * Custo: O(h).
	 */
	@Override
	public Node predecessor(Node node) {
		if (node == null) {
			return null;
		}
		if (node.getLeft() != null) {
			return maximum(node.getLeft());
		}
		Node parent = node.getParent();
		while (parent != null && node == parent.getLeft()) {
			node = parent;
			parent = parent.getParent();
		}
		return parent;
	}

	/**
	 * sucessor: retorna o nó com o menor valor maior que o valor de "node"
	 * (o próximo na ordem crescente), ou null se não existir.
	 * Caso 1: se o nó tem filho direito, o sucessor é o mínimo da subárvore direita.
	 * Caso 2: caso contrário, sobe pelos pais até encontrar um ancestral do qual
	 * o nó esteja na subárvore esquerda; esse ancestral é o sucessor. Se a subida
	 * chegar à raiz sem isso acontecer, o nó é o maior da árvore e retorna null.
	 * Custo: O(h).
	 */
	@Override
	public Node sucessor(Node node) {
		if (node == null) {
			return null;
		}
		if (node.getRight() != null) {
			return minimum(node.getRight());
		}
		Node parent = node.getParent();
		while (parent != null && node == parent.getRight()) {
			node = parent;
			parent = parent.getParent();
		}
		return parent;
	}

	/**
	 * remove: remove da árvore o nó que contém o valor informado (se existir).
	 * Primeiro localiza o nó com search(). Se não existir, nada é feito.
	 * Há três casos:
	 *  1) Nó folha: o apontador do pai para ele passa a ser null.
	 *  2) Nó com um único filho: o filho ocupa o lugar do nó (o pai do nó passa a
	 *     apontar para o filho e o pai do filho passa a ser o pai do nó).
	 *  3) Nó com dois filhos: encontra-se o sucessor (mínimo da subárvore direita),
	 *     que não tem filho esquerdo; copia-se o valor do sucessor para o nó e remove-se
	 *     o nó do sucessor, que cai no caso 1 ou 2.
	 * Se o nó removido for a raiz, root é atualizado.
	 * Custo: O(h).
	 */
	@Override
	public void remove(Integer value) {
		Node node = search(value);
		if (node == null) {
			return;
		}
		if (node.getLeft() != null && node.getRight() != null) {
			Node succ = minimum(node.getRight());
			node.setValue(succ.getValue());
			node = succ; // agora removemos o nó do sucessor (no máximo 1 filho)
		}
		Node child = (node.getLeft() != null) ? node.getLeft() : node.getRight();
		Node parent = node.getParent();
		if (child != null) {
			child.setParent(parent);
		}
		if (parent == null) {
			this.root = child;
		} else if (node == parent.getLeft()) {
			parent.setLeft(child);
		} else {
			parent.setRight(child);
		}
		node.setParent(null);
		node.setLeft(null);
		node.setRight(null);
	}

	/**
	 * preOrder: percorre a árvore em pré-ordem (raiz, esquerda, direita) e
	 * devolve os valores em um vetor. Usa um ArrayList preenchido pelo auxiliar
	 * recursivo preOrder(Node, List), que visita o nó antes de seus filhos.
	 * Árvore vazia retorna vetor de tamanho 0. Custo: O(n).
	 */
	@Override
	public Integer[] preOrder() {
		ArrayList<Integer> list = new ArrayList<Integer>();
		preOrder(this.root, list);
		return list.toArray(new Integer[0]);
	}

	private void preOrder(Node node, ArrayList<Integer> list) {
		if (node == null) {
			return;
		}
		list.add(node.getValue());
		preOrder(node.getLeft(), list);
		preOrder(node.getRight(), list);
	}

	/**
	 * order: percorre a árvore em ordem (esquerda, raiz, direita) e devolve os
	 * valores em um vetor. Em uma BST o resultado sai em ordem crescente.
	 * Usa o auxiliar recursivo order(Node, List), que visita a subárvore esquerda,
	 * depois o nó e depois a subárvore direita. Árvore vazia retorna vetor de
	 * tamanho 0. Custo: O(n).
	 */
	@Override
	public Integer[] order() {
		ArrayList<Integer> list = new ArrayList<Integer>();
		order(this.root, list);
		return list.toArray(new Integer[0]);
	}

	private void order(Node node, ArrayList<Integer> list) {
		if (node == null) {
			return;
		}
		order(node.getLeft(), list);
		list.add(node.getValue());
		order(node.getRight(), list);
	}

	/**
	 * postOrder: percorre a árvore em pós-ordem (esquerda, direita, raiz) e
	 * devolve os valores em um vetor. Usa o auxiliar recursivo
	 * postOrder(Node, List), que visita os dois filhos antes do próprio nó.
	 * Árvore vazia retorna vetor de tamanho 0. Custo: O(n).
	 */
	@Override
	public Integer[] postOrder() {
		ArrayList<Integer> list = new ArrayList<Integer>();
		postOrder(this.root, list);
		return list.toArray(new Integer[0]);
	}

	private void postOrder(Node node, ArrayList<Integer> list) {
		if (node == null) {
			return;
		}
		postOrder(node.getLeft(), list);
		postOrder(node.getRight(), list);
		list.add(node.getValue());
	}

	/**
	 * size: calcula a quantidade de nós da árvore.
	 * Usa o auxiliar recursivo size(Node): nó nulo vale 0; caso contrário,
	 * 1 + tamanho da subárvore esquerda + tamanho da subárvore direita.
	 * Custo: O(n).
	 */
	@Override
	public int size() {
		return size(this.root);
	}

	private int size(Node node) {
		if (node == null) {
			return 0;
		}
		return 1 + size(node.getLeft()) + size(node.getRight());
	}

	/**
	 * Método de brinde! Não modificar!
	 * Este método implementa uma busca em largura usando uma fila e pode
	 * ajudar vocês a testarem a implementação da árvore.
	 * @return
	 */
    public ArrayList<Integer> bfs() {
        ArrayList<Integer> list = new ArrayList<Integer>();
        Deque<Node> queue = new LinkedList<Node>();
        
        if (!isEmpty()) {
            queue.addLast(this.root);
            while (!queue.isEmpty()) {
                Node current = queue.removeFirst();
                
                list.add(current.getValue());
                
                if(current.getLeft() != null) 
                    queue.addLast(current.getLeft());
                if(current.getRight() != null) 
                    queue.addLast(current.getRight());   
            }
        }
        return list;
    }

}

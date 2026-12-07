package list;

public class LinkedList implements LinkedList_IF{

	private No head;  
	private No tail;  
	private int size;
 
	@Override
	public boolean isEmpty() { // verifica se a lista está vazia
		return size == 0;
	}
 
	@Override
	public int size() { // retorna o tamanho da lista
		return size;
	}
 
	@Override
	public No search(Integer elemento) { // função para buscar o valor dentro da lista
		No atual = head;
		while (atual != null) { // percorre a lista até chegar no ultimo elemento
			if (atual.getDado() == null ? elemento == null : atual.getDado().equals(elemento)) { // verifica se o elemento da lista é igual o elemento que deseja encontra
				return atual; // retorna o nó se tiver na lista
			}
			atual = atual.getNext();
		}
		return null; // retorna null se o elemento não estiver na lista
	}
 
	@Override
	public void insertFirst(Integer novoElemento) { // insere um elemento no começo da lista (no head)
		No novo = new No(novoElemento);
		if (isEmpty()) { // se a lista estiver vazia esse novo nó sera head e tail
			head = novo;
			tail = novo;
		} else { // caso contrário 
			novo.setNext(head); // o next do novo nó aponta para o antigo head
			head.setPrev(novo); // o prev agora aponta para o novo nó 
			head = novo; // o novo nó agora vira o começo(head)
		}
		size++; // incrementa o tamanho da lista
	}
 
	@Override
	public void insertLast(Integer novoElemento) { // insere uma elemento no final da lista (no tail) 
		No novo = new No(novoElemento);
		if (isEmpty()) { // se a lista estiver vazia esse novo nó sera head e tail 
			head = novo;
			tail = novo;
		} else { // caso contrario
			novo.setPrev(tail); // o prev do novo nó agora aponta para o tail
			tail.setNext(novo); // o next do tail agora aponta para o novo nó
			tail = novo; // o tail agora é atualizado e virando o novo nó 
		}
		size++; // incrementa o tamanho da lista
	}
 
	@Override
	public No remove(Integer elemento) { // remove o primeiro nó que seja igual o valor informado e o retorna 
		No alvo = search(elemento); // usa a função de encontrar elemento para buscar o nó
		if (alvo == null) {
			return null; // elemento não está na lista
		}
		if (alvo == head) {
			return removeInicio(); // remove o elemento caso seja o primeiro elemento da lista direto, assim sem precisar percorrer a lista
		}
		if (alvo == tail) {
			return removeFinal(); // remove o elemento caso seja o ultimo elemento da lista direto, assim sem precisar percorrer a lista
		}
		// nó do meio: religa os vizinhos entre si
		alvo.getPrev().setNext(alvo.getNext()); // faz o nó anterior apontar para o next do nó depois do elemento pulando o nó removido
		alvo.getNext().setPrev(alvo.getPrev()); // o prev do nó depois do elemento encontrado aponta para nó anterio pulando o nó removido
		alvo.setNext(null); // essa linha e a próxima remove o head e o tail do nó removido
		alvo.setPrev(null);
		size--; // diminui o tamanho da lista
		return alvo;
	}
 
	@Override
	public No removeInicio() { // remove o primeiro elemento e o retorna
		if (isEmpty()) { // verifica se a lista está vazia, se tiver retorna null
			return null;
		}
		No removido = head; // guarda o nó que será removido
		if (head == tail) { // verifica se a lista possui apenas um elemento
			head = null;
			tail = null; // o head e o tail ficam null, assim deixando a lista vazia
		} else {
			head = head.getNext(); // o head se torna o next do antigo head que será removido
			head.setPrev(null); // tira a referencia do nó que sera removido da lista
		}
		removido.setNext(null);
		removido.setPrev(null); // remove as referencias que o nó removido tinha da lista
		size--; // diminui o tamanho da lista
		return removido;
	}
 
	@Override
	public No removeFinal() { // remove o final elemento e o retorna
		if (isEmpty()) { // verifica se a lista está vazia, se tiver retorna null
			return null;
		}
		No removido = tail; // guarda o nó que será removido
		if (head == tail) { // verifica se a lista possui apenas um elemento
			head = null;
			tail = null; // o head e o tail ficam null, assim deixando a lista vazia
		} else {
			tail = tail.getPrev(); // o tail se torna o prev do será removido
			tail.setNext(null); // o next do novo tail vira null
		}
		removido.setNext(null);
		removido.setPrev(null); // remove as referencias que o nó removido tinha da lista
		size--; // diminui o tamanho da lista
		return removido;
	}
 
	@Override
	public No[] toArray() { // Retorna um array com os nós da lista, na ordem do head ao tail.
		No[] array = new No[size]; // cria um array do tamanho da lista
		No atual = head; // pega o primeiro nó da lista
		int i = 0; // indice para demarcar a posicao orginal de cada elemento
		while (atual != null) { // percorre a lista  do head até o fim
			array[i++] = atual; // adiciona no nó na posicao vazia da lista 
			atual = atual.getNext(); // atualiza para o proximo nó
		}
		return array; // retorna o array de nós da lista
	}
}


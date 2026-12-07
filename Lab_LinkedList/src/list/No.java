package list;

public class No {
	private Integer dado;
    private No next;
	private No prev;

	public No() { // cria um nó vazio
	}
	
	public No(Integer dado) { // cria um nó com dado, mas sem prev e next por ainda não está na lista, podendo ser adicionado na lista atraves dos set´s
		this.dado = dado;
	}
	
	public Integer getDado() { //Manter o nome desta função. Ela será utilizada nos testes
		return dado;
	}

	public No getPrev(){ //Manter o nome desta função. Ela será utilizada nos testes
		return prev;
	}

	public No getNext(){ //Manter o nome desta função. Ela será utilizada nos testes
		return next;
	}
	
	public void setDado(Integer dado) { // altera o dado armazenado no nó.
		this.dado = dado;
	}
 
	public void setNext(No next) { // altera a referência para o próximo nó.
		this.next = next;
	}
 
	public void setPrev(No prev) { // altera a referência para o nó anterior.
		this.prev = prev;
	}
}

package labEstruturaQ4;

public class Pessoa {
	private String nome;
	private int idade;
	private String CPF;
	
	public Pessoa(String nome, int idade, String CPF) {
		this.nome = nome;
		this.idade = idade;
		this.CPF = CPF;
	}

	public String getCPF() {
		return CPF;
	}

	public String getNome() {
		return nome;
	}

	public int getIdade() {
		return idade;
	}
	
	public String dadosPessoa() {
		return "nome = " + nome + " | idade = " + idade + " | CPF = " + CPF;
	}
}

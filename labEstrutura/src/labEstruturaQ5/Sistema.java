package labEstruturaQ5;
import labEstruturaQ4.Pessoa;
import java.util.List;
import java.util.ArrayList;


public class Sistema {
	private List<Pessoa> pessoas;
	
	public Sistema() {
		this.pessoas = new ArrayList<Pessoa>();
	}
	
	private Pessoa verificarPessoa(String cpf) {
		for (Pessoa p : pessoas) {
			if(p.getCPF().equals(cpf)) {
				return p;
			}
		}
		return null;
	}
	
	public boolean cadastrarPessoa(String nome, int idade, String cpf) {
		if(verificarPessoa(cpf) != null) {
			return false;
		}
		Pessoa p = new Pessoa(nome, idade, cpf);
		pessoas.add(p);
		return true;
	}
	
	public boolean cadastrarEstudante(String nome, int idade, String cpf, String matricula, String curso) {
		if(verificarPessoa(cpf) != null) {
			return false;
		}
		Pessoa p = new Estudante(nome, idade, cpf, matricula, curso);
		pessoas.add(p);
		return true;
	}
	
	public String dadosPessoa(String cpf) {
		for (Pessoa p : pessoas) {
			if(p.getCPF().equals(cpf)) {
				return p.dadosPessoa();
			}
		}
		return "pessoa não encontrada";
	}
}

package labEstruturaQ5;

import labEstruturaQ4.Pessoa;

public class Estudante extends Pessoa{
	private String Matricula;
	private String Curso;
	
	public Estudante(String nome, int idade, String cPF, String matricula, String curso) {
		super(nome, idade, cPF);
		this.Matricula = matricula;
		this.Curso = curso;
	}

	public String getCurso() {
		return Curso;
	}

	@Override
	public String dadosPessoa() {
		return super.dadosPessoa() + " | matricula = " + getMatricula() + " | curso = " + getCurso();
	}

	public String getMatricula() {
		return Matricula;
	} 
}

package labEstruturaQ5;
import java.util.Scanner;

public class Controlador {
	private Scanner input;
	private Sistema sistema;

	public Controlador() {
		this.sistema = new Sistema();
		this.input = new Scanner(System.in);
	}
	
	public void iniciar() {
		int opc = -1;
		while(opc != 0) {
			menu();
			System.out.println("digite sua opcao: ");
			opc = input.nextInt();
			opcao(opc);
		}
	}
	
	private void menu() {
		System.out.println("1 - cadastrar pessoa");
		System.out.println("2 - cadastrar estudante");
		System.out.println("3 - verificar dados");
		System.out.println("0 - sair");
	}
	
	private void opcao(int opc) {
		String nome, cpf, curso, matricula;
		int idade;
		switch (opc) {
			case 1:
				System.out.println("digite o nome: ");
				nome = input.next();
				System.out.println("digite o idade: ");
				idade = input.nextInt();
				System.out.println("digite o CPF: ");
				cpf = input.next();
				
				if(sistema.cadastrarPessoa(nome, idade, cpf)) {
					System.out.println("pessoa cadastrada");
				}else {
					System.out.println("pessoa nao cadastrada");
				}
				
				break;
			case 2:
				System.out.println("digite o nome: ");
				nome = input.next();
				System.out.println("digite o idade: ");
				idade = input.nextInt();
				System.out.println("digite o CPF: ");
				cpf = input.next();
				System.out.println("digite a matricula: ");
				matricula = input.next();
				System.out.println("digite o curso: ");
				curso = input.next();
				
				if(sistema.cadastrarEstudante(nome, idade, cpf, matricula, curso)) {
					System.out.println("estudante cadastrado");
				}else {
					System.out.println("estudante nao cadastrado");
				}
				
				break;
			case 3:
				System.out.println("digite o CPF: ");
				cpf = input.next();
				System.out.println(sistema.dadosPessoa(cpf));
				
				break;
			case 0:
				System.out.println("encerrando");
				break;
			default:
				System.out.println("opcao invalida");
				break;
		}
	}
}

package labEstruturaQ6;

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
		System.out.println("1 - cadastrar livro");
		System.out.println("2 - cadastrar usuario");
		System.out.println("3 - emprestar livro");
		System.out.println("4 - devolver livro");
		System.out.println("5 - listar livros disponiveis");
		System.out.println("6 - listar livros emprestados");
		System.out.println("0 - sair");
	}

	private void opcao(int opc) {
		String titulo, autor, nome, cpf;
		int anoPublicacao;
		switch (opc) {
			case 1:
				System.out.println("digite o titulo: ");
				titulo = input.next();
				System.out.println("digite o autor: ");
				autor = input.next();
				System.out.println("digite o ano de publicacao: ");
				anoPublicacao = input.nextInt();

				if(sistema.cadastarLivro(titulo, autor, anoPublicacao)) {
					System.out.println("livro cadastrado");
				}else {
					System.out.println("livro nao cadastrado");
				}

				break;
			case 2:
				System.out.println("digite o nome: ");
				nome = input.next();
				System.out.println("digite o CPF: ");
				cpf = input.next();

				if(sistema.cadastrarUsuario(nome, cpf)) {
					System.out.println("usuario cadastrado");
				}else {
					System.out.println("usuario nao cadastrado");
				}

				break;
			case 3:
				System.out.println("digite o titulo: ");
				titulo = input.next();
				System.out.println("digite o autor: ");
				autor = input.next();
				System.out.println("digite o ano de publicacao: ");
				anoPublicacao = input.nextInt();
				System.out.println("digite o nome do usuario: ");
				nome = input.next();
				System.out.println("digite o CPF: ");
				cpf = input.next();

				if(sistema.emprestarLivro(titulo, autor, anoPublicacao, nome, cpf)) {
					System.out.println("livro emprestado");
				}else {
					System.out.println("livro nao emprestado");
				}

				break;
			case 4:
				System.out.println("digite o titulo: ");
				titulo = input.next();
				System.out.println("digite o autor: ");
				autor = input.next();
				System.out.println("digite o ano de publicacao: ");
				anoPublicacao = input.nextInt();

				if(sistema.devolverLivro(titulo, autor, anoPublicacao)) {
					System.out.println("livro devolvido");
				}else {
					System.out.println("livro nao devolvido");
				}

				break;
			case 5:
				sistema.listarLivrosDisponiveis();
				break;
			case 6:
				sistema.listarLivrosEmprestados();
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
package labEstruturaQ6;

public class Sistema {
	private Biblioteca biblioteca;

	public Sistema() {
		this.biblioteca = new Biblioteca();
	}
	
	public boolean cadastarLivro(String titulo, String autor, int anoPublicacao) {
		Livro livro = new Livro(titulo, autor, anoPublicacao);
		biblioteca.cadastrarLivro(livro);
		return true;
	}
	
	public boolean cadastrarUsuario(String nome, String cpf) {
		Usuario usuario = new Usuario(nome, cpf);
		return biblioteca.cadastrarUsuario(usuario);
	}
	
	public boolean emprestarLivro(String titulo, String autor, int anoPublicacao, String nome, String cpf) {
		Livro livro = new Livro(titulo, autor, anoPublicacao);
		Usuario usuario = new Usuario(nome, cpf);
		return biblioteca.emprestarLivro(livro, usuario);
	}
	
	public boolean devolverLivro(String titulo, String autor, int anoPublicacao) {
		Livro livro = new Livro(titulo, autor, anoPublicacao);
		return biblioteca.devolverLivro(livro);
	}
	
	public void listarLivrosDisponiveis() {
		biblioteca.listarDisponiveis();
	}
	
	public void listarLivrosEmprestados() {
		biblioteca.listarEmprestados();
	}
}

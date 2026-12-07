package labEstruturaQ6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    private Map<Livro, Usuario> emprestimos = new HashMap<>();

    private boolean verificaUsuarioRepetido(String cpf) {
    	for(Usuario u: usuarios) {
    		if(u.getCpf().equals(cpf)) {
    			return true;
    		}
    	}
    	return false;
    }
    
    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public boolean cadastrarUsuario(Usuario usuario) {
    	String cpf = usuario.getCpf();
    	if(verificaUsuarioRepetido(cpf)) {
    		return false;
    	}
        usuarios.add(usuario);
        return true;
    }

    public boolean emprestarLivro(Livro livro, Usuario usuario) {
        if (!livros.contains(livro)) {
            return false;
        }
        if (livro.isEmprestado()) {
            Usuario atual = emprestimos.get(livro);
            return false;
        }

        livro.setEmprestado(true);
        emprestimos.put(livro, usuario);
        return true;
    }

    public boolean devolverLivro(Livro livro) {
        if (!livro.isEmprestado() || !emprestimos.containsKey(livro)) {
            return false;
        }

        Usuario usuario = emprestimos.remove(livro);
        livro.setEmprestado(false);
        return true;
    }

    public void listarDisponiveis() {
        System.out.println("Livros disponíveis:");
        for (Livro l : livros) {
            if (!l.isEmprestado()) {
                System.out.println(" - " + l);
            }
        }
    }

    public void listarEmprestados() {
        System.out.println("Livros emprestados:");
        if (emprestimos.isEmpty()) {
            System.out.println(" (nenhum)");
            return;
        }
        for (Map.Entry<Livro, Usuario> entry : emprestimos.entrySet()) {
            System.out.println(" - " + entry.getKey() + " -> com " + entry.getValue().getNome());
        }
    }
}

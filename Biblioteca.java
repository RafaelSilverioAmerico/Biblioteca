import java.util.*;

class Biblioteca {

	private ArrayList<Livro> livros = new ArrayList<Livro>();

	public void cadastraLivro(Livro livro) {

		livros.add(livro);
	}

	public void listarLivros() {

		for (Livro l : livros ) {

			System.out.println(l);
		}

	}	

	public Livro buscarLivro(String titulo) {

		for (Livro l : livros) {

			if (l.getTitulo().equals(titulo)) {

				return l;
			}
		}

		return null;
	}

	public void emprestarLivro(String titulo) {

		Livro livro = buscarLivro(titulo);

		if (livro != null && livro.isDisponivel()) {
			livro.setDisponivel(false);
			System.out.println("Livro emprestado!");
		} else 
		{
			System.out.println("Livro indisponível ou não encontrado.");
		}

	}

	public void devolverLivro(String titulo) {

		Livro livro = buscarLivro(titulo);

		if (livro != null) {
			livro.setDisponivel(true);
			System.out.println("Livro devolvido!");
		} else {
			System.out.println("Livro não encontrado.");
		}
	}
	
	
}
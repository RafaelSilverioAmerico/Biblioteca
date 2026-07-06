import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		Biblioteca biblioteca = new Biblioteca();

		int opcao = 0;

		while(opcao != 5) {

			System.out.println(" ========= BIBLIOTECA ========= ");
			System.out.println();
			System.out.println(" 1 - Cadastrar livro ");
			System.out.println();
			System.out.println(" 2 - Listar livros ");
			System.out.println();
			System.out.println(" 3 - Emprestar livro ");
			System.out.println();
			System.out.println(" 4 - Devolver livro ");
			System.out.println();
			System.out.println(" 5 - Sair ");

			opcao = scan.nextInt();

			String titulo;

			switch(opcao) {

			case 1:
				scan.nextLine();

				System.out.print("Titulo do livro: ");
				titulo = scan.nextLine();

				System.out.print("Autor: ");
				String autor = scan.nextLine();

				System.out.print("Ano: ");
				int ano = scan.nextInt();

				Livro livro = new Livro(titulo, autor, ano);
				biblioteca.cadastraLivro(livro);

				System.out.println("Livro Cadastrado com sucesso: ");
				break;

			case 2:

				biblioteca.listarLivros();
				break;

			case 3:
                 
                scan.nextLine();
                System.out.print("Digite o título: "); 
				titulo = scan.nextLine();
				biblioteca.emprestarLivro(titulo);
				break;

			case 4:

                scan.nextLine();
				System.out.print("Digite o titulo: ");
				titulo = scan.nextLine();

				biblioteca.devolverLivro(titulo);
				break;


			case 5:

				System.out.println("Saindo!!");
                break;

            default:
            	System.out.println("Número inválido. Digite de 1 a 5.");

		    }	
		}
		scan.close();
	}
}
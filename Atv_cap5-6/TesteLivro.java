import java.util.ArrayList;

class Livro {
    String titulo;
    String autor;
    int anoPublicacao;

    Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
    }
}

public class TesteLivro {
    public static void main(String[] args) {
        ArrayList<Livro> livros = new ArrayList<>();

        livros.add(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        livros.add(new Livro("O Cortiço", "Aluísio Azevedo", 1890));
        livros.add(new Livro("Capitães da Areia", "Jorge Amado", 1937));

        for (Livro l : livros) {
            System.out.println(l.titulo);
        }
    }
}

//Array: coleção homogênea (mesmo tipo). Struct/Classe: coleção heterogênea (diferentes tipos de dados relacionados).
//Usar array quando há apenas valores do mesmo tipo. Usar struct/classe quando os dados têm múltiplos atributos e precisam de organização.

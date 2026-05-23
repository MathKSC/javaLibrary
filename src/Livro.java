public class Livro {

    String nome;
    String autor;
    int paginas;

    public Livro(String nome, String autor, int paginas) {
        this.nome = nome;
        this.autor = autor;
        this.paginas = paginas;
    }

    @Override
    public String toString() {
        return "Livro: " + nome +
                ", Autor: " + autor +
                ", Paginas: " + paginas;
    }
}
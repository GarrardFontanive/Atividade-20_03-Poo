public class Livro extends ProdutoX {
    private String autor;

    public Livro(String nome, double valor, String autor) {
        super(nome, valor);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return "Livro{nome='" + getNome() + "', valor=" + getValor() + ", autor='" + autor + "'}";
    }
}

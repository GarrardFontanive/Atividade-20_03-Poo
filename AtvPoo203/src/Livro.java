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
        final StringBuilder sb = new StringBuilder("Livro{");
        sb.append("autor='").append(autor).append('\'');
        sb.append('}');
        return sb.toString();
    }
}

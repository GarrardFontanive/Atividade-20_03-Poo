public class ProdutoX {
    private String nome;
    private double valor;

    public ProdutoX(String nome, double valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "ProdutoX{nome='" + nome + "', valor=" + valor + "}";
    }
}

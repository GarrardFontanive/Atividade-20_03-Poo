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
        final StringBuilder sb = new StringBuilder("ProdutoX{");
        sb.append("nome='").append(nome).append('\'');
        sb.append(", valor=").append(valor);
        sb.append('}');
        return sb.toString();
    }
}

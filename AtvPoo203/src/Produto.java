public class Produto<T> {
    private T id;
    private double valor;
    private String dataFabricacao;
    private String dataVencimento;

    public Produto(T id, double valor, String dataFabricacao, String dataVencimento) {
        this.id = id;
        this.valor = valor;
        this.dataFabricacao = dataFabricacao;
        this.dataVencimento = dataVencimento;
    }

    public T getId() {
        return id;
    }

    public double getValor() {
        return valor;
    }

    public String getDataFabricacao() {
        return dataFabricacao;
    }

    public String getDataVencimento() {
        return dataVencimento;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Produto{");
        sb.append("id=").append(id);
        sb.append(", valor=").append(valor);
        sb.append(", dataFabricacao='").append(dataFabricacao).append('\'');
        sb.append(", dataVencimento='").append(dataVencimento).append('\'');
        sb.append('}');
        return sb.toString();
    }
}

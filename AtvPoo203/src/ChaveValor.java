public class ChaveValor<T> {
    private String chave;
    private T valor;

    public ChaveValor(String chave, T valor) {
        this.chave = chave;
        this.valor = valor;
    }

    public String getChave() {
        return chave;
    }

    public T getValor() {
        return valor;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("ChaveValor{");
        sb.append("chave='").append(chave).append('\'');
        sb.append(", valor=").append(valor);
        sb.append('}');
        return sb.toString();
    }
}

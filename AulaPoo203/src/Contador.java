public class Contador <T,E>{
    private T tam;
    private E elemento;

    public Contador(T tam, E elemento) {
        this.tam = tam;
        this.elemento = elemento;
    }

    public T getTam() {
        return tam;
    }

    public void setTam(T tam) {
        this.tam = tam;
    }

    public E getElemento() {
        return elemento;
    }

    public void setElemento(E elemento) {
        this.elemento = elemento;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Contador{");
        sb.append("tam=").append(tam);
        sb.append(", elemento=").append(elemento);
        sb.append('}');
        return sb.toString();
    }
}


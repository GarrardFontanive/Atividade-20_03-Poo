import java.util.ArrayList;
import java.util.List;

public class EstruturaChaveValor<T> {
    private List<ChaveValor<T>> lista;

    public EstruturaChaveValor() {
        lista = new ArrayList<ChaveValor<T>>();
    }

    public boolean add(String chave, T valor) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getChave().equals(chave)) {
                return false;
            }
        }
        lista.add(new ChaveValor<T>(chave, valor));
        return true;
    }

    public ChaveValor<T> buscar(String chave) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getChave().equals(chave)) {
                return lista.get(i);
            }
        }
        return null;
    }
}

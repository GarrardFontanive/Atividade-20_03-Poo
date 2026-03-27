public class MainExercicio3 {
    public static void main(String[] args) {
        Pedido<Livro> pedido = new Pedido<Livro>();

        pedido.adicionarProduto(new Livro("Java Basico", 59.90, "Carlos"));
        pedido.adicionarProduto(new Livro("POO", 72.50, "Cauane"));

        pedido.mostrarProdutos();
    }
}

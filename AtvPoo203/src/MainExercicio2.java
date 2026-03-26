public class MainExercicio2 {
    public static void main(String[] args) {
        Produto<Integer> produto1 = new Produto<Integer>(101, 25.90, "10/03/2026", "10/03/2027");
        Produto<String> produto2 = new Produto<String>("AB-55", 49.90, "01/02/2026", "01/02/2027");

        System.out.println(produto1);
        System.out.println(produto2);
    }
}

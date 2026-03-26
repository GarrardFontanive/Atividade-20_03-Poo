public class MainExercicio1 {
    public static void main(String[] args) {
        Caixa<String> texto = new Caixa<String>("Oi");
        Caixa<Integer> numero = new Caixa<Integer>(10);
        Caixa<Aluno> aluno = new Caixa<Aluno>(new Aluno("Marina", 20));

        String x = texto.getDado();
        Integer y = numero.getDado();
        Aluno z = aluno.getDado();

        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
    }
}

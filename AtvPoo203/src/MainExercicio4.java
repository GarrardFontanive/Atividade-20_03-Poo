public class MainExercicio4 {
    public static void main(String[] args) {
        EstruturaChaveValor<Integer> estrutura = new EstruturaChaveValor<Integer>();

        System.out.println(estrutura.add("idade", 20));
        System.out.println(estrutura.add("nota", 95));
        System.out.println(estrutura.add("idade", 30));

        System.out.println(estrutura.buscar("idade"));
        System.out.println(estrutura.buscar("nota"));
        System.out.println(estrutura.buscar("faltas"));
    }
}

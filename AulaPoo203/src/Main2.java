public class Main2 {
    public static void main (String[] args) {
        Integer[] meuArray = {1,2,3,4,5,6,7};
        Integer valor = 3;
        int count = UtilContador.<Integer>countGreaterThan(meuArray, valor);
        System.out.println(count);
    }
}

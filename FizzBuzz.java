import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FizzBuzz {

    /** Retorna o termo FizzBuzz correspondente a i. */
    public static String termo(int i) {
        if (i % 15 == 0) {          // múltiplo de 3 e 5
            return "FizzBuzz";
        } else if (i % 3 == 0) {
            return "Fizz";
        } else if (i % 5 == 0) {
            return "Buzz";
        }
        return String.valueOf(i);
    }

    /** Retorna a sequência FizzBuzz de 1 até n. */
    public static List<String> sequencia(int n) {
        List<String> resultado = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            resultado.add(termo(i));
        }
        return resultado;
    }

    public static void main(String[] args) {
        int n;
        if (args.length > 0) {
            n = Integer.parseInt(args[0]);
        } else {
            System.out.print("N: ");
            n = new Scanner(System.in).nextInt();
        }
        for (String s : sequencia(n)) {
            System.out.println(s);
        }
    }
}

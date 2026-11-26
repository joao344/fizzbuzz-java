import java.util.List;

public class FizzBuzzTest {

    private static int falhas = 0;

    private static void verifica(String nome, Object esperado, Object obtido) {
        if (esperado.equals(obtido)) {
            System.out.println("OK    " + nome);
        } else {
            System.out.println("FALHA " + nome + ": esperado " + esperado + ", obtido " + obtido);
            falhas++;
        }
    }

    public static void main(String[] args) {
        verifica("número comum", "7", FizzBuzz.termo(7));
        verifica("múltiplo de 3", "Fizz", FizzBuzz.termo(9));
        verifica("múltiplo de 5", "Buzz", FizzBuzz.termo(10));
        verifica("múltiplo de 3 e 5", "FizzBuzz", FizzBuzz.termo(30));
        verifica("sequência até 15", List.of(
                "1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8",
                "Fizz", "Buzz", "11", "Fizz", "13", "14", "FizzBuzz"),
                FizzBuzz.sequencia(15));
        verifica("N = 0 gera lista vazia", List.of(), FizzBuzz.sequencia(0));

        if (falhas > 0) {
            System.out.println(falhas + " teste(s) falharam");
            System.exit(1);
        }
        System.out.println("Todos os testes passaram");
    }
}

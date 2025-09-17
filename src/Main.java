import exercicios.*;

import java.util.List;

public class Main {

    private static List<Exercicio> exercicios = List.of(new Exercicio1(), new Exercicio2(), new Exercicio3(), new Exercicio4(), new Exercicio5(), new Exercicio6(), new Exercicio7(), new Exercicio8());

    public static void main(String[] args) {
        exercicios.forEach(Exercicio::executar);
    }
}

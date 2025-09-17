package exercicios;

import exercicios.models.exSeven.*;

import java.util.ArrayList;
import java.util.List;

public class Exercicio7 implements Exercicio {

    public static int intvalue = 0;
    @Override
    public void executar() {
        System.out.println("Executando exercicio 7");

        List<IRepository<Entity, ID>> database = new ArrayList<>();
        List<String> entidadesNoDatabase = List.of("produto", "funcionario");
        int databaseProductIndex = 0;
        int datbaseFunctionaryIndex = 1;
        database.add(new InMemoryRepository<Entity, ID>());
        database.add(new InMemoryRepository<Entity, ID>());

        var p1 = new ProdutoEntity("chocolate", 12.2, 2);
        var p2 = new ProdutoEntity("limao", 1.0, 10);

        System.out.println("Adicionando no banco de dados o chocolate e o morango");
        database.get(databaseProductIndex).salvar(p1);
        database.get(databaseProductIndex).salvar(p2);

        System.out.println("Listando todos os itens do produto");
        var lista = database.get(databaseProductIndex).listarTodos();
        lista.forEach(p -> System.out.println((ProdutoEntity) p));

        System.out.println("buscando por ID");
        var product = database.get(databaseProductIndex).buscarPorId(new ID(1));
        product.ifPresent(p -> System.out.println((ProdutoEntity) p));

        System.out.println("deletando 1 item e re-deletando ele");
        database.get(databaseProductIndex).remover(p1);
        try {
            database.get(databaseProductIndex).remover(p1);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println(e.getMessage());
        }


    }


}

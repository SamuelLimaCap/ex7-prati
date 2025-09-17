package exercicios.models.exSeven;

import java.util.List;
import java.util.Optional;

public interface IRepository<T extends Entity, ID> {
    void salvar(T entity);

    Optional<T> buscarPorId(exercicios.models.exSeven.ID id);

    List<T> listarTodos();

    boolean remover(Entity entity);

}

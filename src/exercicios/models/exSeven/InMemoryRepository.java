package exercicios.models.exSeven;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryRepository<T extends Entity, ID> implements IRepository<T, ID> {

    private Map<exercicios.models.exSeven.ID, T> map = new HashMap<>();

    @Override
    public void salvar(T entity) {
        map.put(entity.getId(), entity);
    }

    @Override
    public Optional<T> buscarPorId(exercicios.models.exSeven.ID id) {
        return Optional.of(map.get(id));
    }

    @Override
    public List<T> listarTodos() {
        return map.values().stream().toList(); //toList gera uma lista imutavel secundo a doc do java 21
    }

    @Override
    public boolean remover(Entity entity) {
        if (map.containsValue(entity)) {
            map.remove(entity.getId());
            return true;
        }
        throw new EntidadeNaoEncontradaException("Não existe essa entidade");
    }
}

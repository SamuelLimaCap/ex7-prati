package exercicios.models.exSeven;

import exercicios.Exercicio7;

public class Entity {
    private ID  id;
    public ID getId() {
        return id;
    }
    public void setId(ID id) {}

    public Entity(ID id) {
        this.id = new ID(Exercicio7.intvalue);
        Exercicio7.intvalue++;
    }
}

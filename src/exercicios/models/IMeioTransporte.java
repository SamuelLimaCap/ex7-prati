package exercicios.models;

public interface IMeioTransporte {

    String MEDIDA = "KM/H";

    void acelerar(double valor);

    void frear();
}

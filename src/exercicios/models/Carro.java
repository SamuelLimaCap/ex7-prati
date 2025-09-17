package exercicios.models;

public class Carro implements IMeioTransporte {
    double velocidade = 0;
    double limite = 100;

    @Override
    public void acelerar(double valor) {
        if (velocidade + valor > limite) {
            throw new IllegalArgumentException("O carro não suporta andar a mais que 100 por hora");
        }

        velocidade += valor;
        System.out.println("Acelerando o carro.");
        System.out.println("Velocidade: " + velocidade + MEDIDA);
    }

    @Override
    public void frear() {
        if (velocidade == 0) throw new IllegalArgumentException("Ops, carro já está parado!");
        velocidade = 0;

        System.out.println("Freando o carro.");

    }
}

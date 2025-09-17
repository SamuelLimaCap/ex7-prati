package exercicios.models;

public class Bicicleta implements IMeioTransporte{
    double velocidade = 0;
    double limite = 25;

    @Override
    public void acelerar(double valor) {
        if (velocidade + valor > limite) {
            throw new IllegalArgumentException("A bicicleta não suporta andar a mais que 100 por hora");
        }

        velocidade += valor;
        System.out.println("Acelerando a bicicleta.");
        System.out.println("Velocidade: " + velocidade + MEDIDA);
    }

    @Override
    public void frear() {
        if (velocidade == 0) throw new IllegalArgumentException("Ops, bicicleta já está parada!");
        velocidade = 0;

        System.out.println("Freando a bicicleta.");

    }
}

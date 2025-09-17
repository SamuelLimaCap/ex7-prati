package exercicios.models;

public class Trem implements IMeioTransporte{
    double velocidade = 0;
    double limite = 90;

    @Override
    public void acelerar(double valor) {
        if (velocidade + valor > limite) {
            throw new IllegalArgumentException("O trem não suporta andar a mais que 100 por hora");
        }

        velocidade += valor;
        System.out.println("Acelerando o trem.");
        System.out.println("Velocidade: " + velocidade + MEDIDA);
    }

    @Override
    public void frear() {
        if (velocidade == 0) throw new IllegalArgumentException("Ops, trem já está parado!");
        velocidade = 0;

        System.out.println("Freando o trem.");

    }
}

package exercicios;

import exercicios.models.Bicicleta;
import exercicios.models.Carro;
import exercicios.models.IMeioTransporte;
import exercicios.models.Trem;

import java.util.List;

public class Exercicio4 implements Exercicio {


    @Override
    public void executar() {
        System.out.println("Executando exercicio 4");
        List<IMeioTransporte> meioTransporteList = List.of(
          new Carro(), new Bicicleta(), new Trem()
        );

        meioTransporteList.forEach(
               meioTransporte -> {
                   try {
                       while (true) {
                           meioTransporte.acelerar(25);
                       }
                   } catch (IllegalArgumentException e) {
                       System.out.println(e.getMessage());
                   } finally {
                        meioTransporte.frear();
                   }
               }
        );

    }
}

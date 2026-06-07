package br.com.joel.factory;

import br.com.joel.carros.FiatSUV;
import br.com.joel.carros.FiatSedan;
import br.com.joel.carros.SUV;
import br.com.joel.carros.Sedan;

public class FabricaFiat implements  FabricaCarros{
    @Override
    public Sedan criarSedan() {
        return new FiatSedan();
    }

    @Override
    public SUV criarSUV() {
        return new FiatSUV();
    }
}

package br.com.joel.factory;

import br.com.joel.carros.SUV;
import br.com.joel.carros.Sedan;

public interface FabricaCarros {

    Sedan criarSedan();

    SUV criarSUV();
}
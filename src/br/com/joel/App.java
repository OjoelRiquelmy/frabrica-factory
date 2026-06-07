package br.com.joel;

import br.com.joel.carros.SUV;
import br.com.joel.carros.Sedan;
import br.com.joel.factory.FabricaCarros;
import br.com.joel.factory.FabricaFiat;

public class App {

    public static void main(String[] args) {

        System.out.println("=== FIAT ===");

        FabricaCarros fiat = new FabricaFiat();

        Sedan sedanFiat = fiat.criarSedan();
        SUV suvFiat = fiat.criarSUV();

        sedanFiat.exibirInfo();
        suvFiat.exibirInfo();

        System.out.println();



    }
}
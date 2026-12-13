package br.com.projetodio.strategy;

public class FreteNormal implements FreteStrategy {

    @Override
    public double calcular(double valorPedido) {
        return valorPedido * 0.05;
    }
}

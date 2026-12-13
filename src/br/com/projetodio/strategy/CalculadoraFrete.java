package br.com.projetodio.strategy;

public class CalculadoraFrete {

    private FreteStrategy strategy;

    public void setStrategy(FreteStrategy strategy) {
        this.strategy = strategy;
    }

    public double calcular(double valorPedido) {
        return strategy.calcular(valorPedido);
    }
}

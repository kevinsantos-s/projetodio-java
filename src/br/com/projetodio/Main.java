package br.com.projetodio;

import br.com.projetodio.facade.PedidoFacade;
import br.com.projetodio.singleton.ConfiguracaoSistema;
import br.com.projetodio.strategy.CalculadoraFrete;
import br.com.projetodio.strategy.FreteExpresso;
import br.com.projetodio.strategy.FreteNormal;
import br.com.projetodio.strategy.FreteRetirada;

public class Main {

    public static void main(String[] args) {
        ConfiguracaoSistema config1 = ConfiguracaoSistema.getInstancia();
        ConfiguracaoSistema config2 = ConfiguracaoSistema.getInstancia();
        System.out.println("Mesma instancia Singleton: " + (config1 == config2));
        System.out.println("Ambiente: " + config1.getAmbiente());

        double valorPedido = 200.0;
        CalculadoraFrete calculadora = new CalculadoraFrete();

        calculadora.setStrategy(new FreteNormal());
        System.out.println("Frete Normal: R$ " + calculadora.calcular(valorPedido));

        calculadora.setStrategy(new FreteExpresso());
        double freteExpresso = calculadora.calcular(valorPedido);
        System.out.println("Frete Expresso: R$ " + freteExpresso);

        calculadora.setStrategy(new FreteRetirada());
        System.out.println("Frete Retirada: R$ " + calculadora.calcular(valorPedido));

        PedidoFacade pedidoFacade = new PedidoFacade();
        pedidoFacade.finalizarPedido("Kevin", "Teclado Mecanico", 1, valorPedido + freteExpresso);
    }
}

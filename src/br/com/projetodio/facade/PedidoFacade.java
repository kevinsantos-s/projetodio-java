package br.com.projetodio.facade;

import br.com.projetodio.subsistema.estoque.EstoqueService;
import br.com.projetodio.subsistema.notificacao.NotificacaoService;

public class PedidoFacade {

    private final EstoqueService estoqueService;
    private final NotificacaoService notificacaoService;

    public PedidoFacade() {
        this.estoqueService = new EstoqueService();
        this.notificacaoService = new NotificacaoService();
    }

    public void finalizarPedido(String cliente, String produto, int quantidade, double valorTotal) {
        if (!estoqueService.verificarDisponibilidade(produto, quantidade)) {
            System.out.println("Produto indisponivel em estoque.");
            return;
        }
        notificacaoService.enviarConfirmacao(cliente, produto, valorTotal);
    }
}

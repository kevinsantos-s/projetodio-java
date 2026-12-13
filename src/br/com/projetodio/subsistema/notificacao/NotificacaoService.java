package br.com.projetodio.subsistema.notificacao;

public class NotificacaoService {

    public void enviarConfirmacao(String cliente, String produto, double total) {
        System.out.println("Notificando " + cliente + ": pedido de " + produto + " confirmado. Total: R$ " + total);
    }
}

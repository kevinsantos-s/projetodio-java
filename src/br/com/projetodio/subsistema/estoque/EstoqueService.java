package br.com.projetodio.subsistema.estoque;

public class EstoqueService {

    public boolean verificarDisponibilidade(String produto, int quantidade) {
        System.out.println("Verificando estoque para " + quantidade + "x " + produto);
        return quantidade > 0;
    }
}

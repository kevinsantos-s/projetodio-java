package br.com.projetodio.singleton;

public class ConfiguracaoSistema {

    private static ConfiguracaoSistema instancia;
    private String ambiente;

    private ConfiguracaoSistema() {
        this.ambiente = "PRODUCAO";
    }

    public static ConfiguracaoSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracaoSistema();
        }
        return instancia;
    }

    public String getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(String ambiente) {
        this.ambiente = ambiente;
    }
}

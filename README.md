# Projeto DIO - Padrões de Projeto em Java Puro

Projeto simples em Java puro demonstrando a aplicação prática de três padrões de projeto clássicos:

- **Singleton**: `ConfiguracaoSistema`
- **Strategy**: `FreteStrategy` (`FreteNormal`, `FreteExpresso`, `FreteRetirada`, `CalculadoraFrete`)
- **Facade**: `PedidoFacade` (integrando `EstoqueService` e `NotificacaoService`)

## Como executar

```bash
javac -d out src/br/com/projetodio/**/*.java src/br/com/projetodio/*.java
java -cp out br.com.projetodio.Main
```

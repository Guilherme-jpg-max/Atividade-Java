/**
 * COMMAND — interface comum a todas as ações da loja.
 * Quem pede a ação (o atendente) só conhece esta interface,
 * não sabe como a ação é feita nem qual serviço a executa.
 */
public interface Comando {
    String getNome();

    void executar() throws Exception;
}

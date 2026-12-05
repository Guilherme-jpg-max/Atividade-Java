/** CONCRETE OBSERVER — mostra na tela o andamento de cada comando. */
public class PainelDeStatus implements ObservadorDeComandos {
    @Override
    public void aoIniciar(Comando comando) {
        Console.log("[PAINEL] INICIOU   " + comando.getNome());
    }

    @Override
    public void aoConcluir(Comando comando, long duracaoMs) {
        Console.log("[PAINEL] CONCLUIU  " + comando.getNome() + " em " + duracaoMs + " ms");
    }

    @Override
    public void aoFalhar(Comando comando, Exception erro) {
        Console.log("[PAINEL] FALHOU    " + comando.getNome() + " -> " + erro.getMessage());
    }
}

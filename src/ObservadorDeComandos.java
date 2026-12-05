/**
 * OBSERVER — quem quiser acompanhar o andamento dos comandos
 * implementa esta interface e se inscreve no ProcessadorDeComandos.
 */
public interface ObservadorDeComandos {
    void aoIniciar(Comando comando);

    void aoConcluir(Comando comando, long duracaoMs);

    void aoFalhar(Comando comando, Exception erro);
}

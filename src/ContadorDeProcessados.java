import java.util.concurrent.atomic.AtomicInteger;

/**
 * CONCRETE OBSERVER — conta sucessos e falhas.
 * É incrementado pela thread trabalhadora e lido pela thread main,
 * por isso usa AtomicInteger (incremento atômico, sem perder contagens).
 */
public class ContadorDeProcessados implements ObservadorDeComandos {
    private final AtomicInteger sucessos = new AtomicInteger();
    private final AtomicInteger falhas = new AtomicInteger();

    @Override
    public void aoIniciar(Comando comando) {
        // este observador não precisa reagir ao início
    }

    @Override
    public void aoConcluir(Comando comando, long duracaoMs) {
        sucessos.incrementAndGet();
    }

    @Override
    public void aoFalhar(Comando comando, Exception erro) {
        falhas.incrementAndGet();
    }

    public int getSucessos() { return sucessos.get(); }
    public int getFalhas() { return falhas.get(); }
}

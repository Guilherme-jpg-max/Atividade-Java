import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * Duplo papel:
 *  - INVOKER do Command: guarda os comandos numa fila e chama executar()
 *    sem saber o que cada um faz.
 *  - SUBJECT do Observer: mantém a lista de observadores e os notifica
 *    quando um comando inicia, termina ou falha.
 *
 * Os comandos são executados numa thread própria ("trabalhador").
 */
public class ProcessadorDeComandos {

    // "Poison pill": comando especial que avisa a thread que é hora de parar.
    private static final Comando FIM = new Comando() {
        public String getNome() { return "FIM"; }
        public void executar() { }
    };

    // Fila thread-safe: main coloca (put), trabalhador retira (take).
    private final BlockingQueue<Comando> fila = new LinkedBlockingQueue<>();

    // Lista segura para ser percorrida por uma thread enquanto outra inscreve observadores.
    private final List<ObservadorDeComandos> observadores = new CopyOnWriteArrayList<>();

    private final Thread trabalhador = new Thread(this::processar, "trabalhador");

    // ---------- Observer: gerenciamento de inscritos ----------
    public void adicionarObservador(ObservadorDeComandos o) {
        observadores.add(o);
    }

    public void removerObservador(ObservadorDeComandos o) {
        observadores.remove(o);
    }

    // ---------- Command: interface usada pelo cliente ----------
    public void enfileirar(Comando comando) {
        fila.add(comando);
        Console.log("Enfileirado: " + comando.getNome() + " (fila: " + fila.size() + ")");
    }

    // ---------- Ciclo de vida da thread ----------
    public void iniciar() {
        trabalhador.start();
    }

    /** Pede o encerramento: os comandos que já estão na fila ainda serão executados. */
    public void encerrar() {
        fila.add(FIM);
    }

    /** Bloqueia quem chamou até a thread trabalhadora terminar. */
    public void aguardarTermino() throws InterruptedException {
        trabalhador.join();
    }

    // ---------- Executado na thread "trabalhador" ----------
    private void processar() {
        Console.log("Thread trabalhadora iniciada, aguardando comandos");
        try {
            while (true) {
                Comando comando = fila.take(); // bloqueia enquanto a fila estiver vazia
                if (comando == FIM) {
                    break;
                }
                notificarInicio(comando);
                long inicio = System.currentTimeMillis();
                try {
                    comando.executar();
                    notificarConclusao(comando, System.currentTimeMillis() - inicio);
                } catch (Exception erro) {
                    notificarFalha(comando, erro); // a falha não derruba a thread
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Console.log("Thread trabalhadora encerrada");
    }

    // ---------- Observer: notificações ----------
    private void notificarInicio(Comando c) {
        for (ObservadorDeComandos o : observadores) o.aoIniciar(c);
    }

    private void notificarConclusao(Comando c, long ms) {
        for (ObservadorDeComandos o : observadores) o.aoConcluir(c, ms);
    }

    private void notificarFalha(Comando c, Exception e) {
        for (ObservadorDeComandos o : observadores) o.aoFalhar(c, e);
    }
}

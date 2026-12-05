/**
 * Saída padronizada: mostra o tempo desde o início e o nome da thread
 * que imprimiu a linha, para deixar a concorrência visível na demonstração.
 */
public final class Console {
    private static final long INICIO = System.currentTimeMillis();

    private Console() { }

    // synchronized: duas threads imprimindo ao mesmo tempo não misturam as linhas
    public static synchronized void log(String mensagem) {
        long ms = System.currentTimeMillis() - INICIO;
        System.out.printf("[%5d ms] [%-11s] %s%n", ms, Thread.currentThread().getName(), mensagem);
    }

    public static void pausa(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

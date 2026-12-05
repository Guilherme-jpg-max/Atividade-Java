/**
 * Dado compartilhado entre threads.
 * A thread principal (main) registra pedidos aqui enquanto a thread
 * trabalhadora lê os totais para gerar o relatório.
 *
 * Os métodos são synchronized: a quantidade e o total sempre mudam juntos,
 * e o relatório nunca lê uma quantidade nova com um total antigo.
 */
public class RegistroDeVendas {
    private int quantidadeDePedidos = 0;
    private double totalFaturado = 0.0;

    public synchronized void registrar(Pedido pedido) {
        quantidadeDePedidos++;
        totalFaturado += pedido.getValor();
    }

    /** Devolve uma "foto" consistente dos dois valores ao mesmo tempo. */
    public synchronized String resumo() {
        return String.format("%d pedido(s), total R$ %.2f", quantidadeDePedidos, totalFaturado);
    }
}

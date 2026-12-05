/** CONCRETE COMMAND — guarda o pedido e o receiver; executar() só delega. */
public class ComandoEmitirNota implements Comando {
    private final ServicoFiscal servico;
    private final Pedido pedido;

    public ComandoEmitirNota(ServicoFiscal servico, Pedido pedido) {
        this.servico = servico;
        this.pedido = pedido;
    }

    @Override
    public String getNome() {
        return "EmitirNota #" + pedido.getNumero();
    }

    @Override
    public void executar() {
        servico.emitirNota(pedido);
    }
}

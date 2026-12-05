/** RECEIVER — sabe de fato como emitir uma nota fiscal. */
public class ServicoFiscal {
    public void emitirNota(Pedido pedido) {
        Console.pausa(300); // simula a comunicação com a SEFAZ
        Console.log(String.format("   NF-e emitida para o pedido #%d (R$ %.2f)",
                pedido.getNumero(), pedido.getValor()));
    }
}

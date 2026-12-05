/** RECEIVER — sabe de fato como enviar e-mails. */
public class ServicoEmail {
    public void enviarConfirmacao(Pedido pedido) {
        Console.pausa(200); // simula o envio
        if (!pedido.getEmail().contains("@")) {
            throw new IllegalArgumentException("e-mail inválido: " + pedido.getEmail());
        }
        Console.log("   E-mail enviado para " + pedido.getEmail());
    }
}

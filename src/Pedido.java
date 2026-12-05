/** Dados de um pedido da loja (objeto simples, imutável). */
public class Pedido {
    private final int numero;
    private final String cliente;
    private final String email;
    private final double valor;

    public Pedido(int numero, String cliente, String email, double valor) {
        this.numero = numero;
        this.cliente = cliente;
        this.email = email;
        this.valor = valor;
    }

    public int getNumero() { return numero; }
    public String getCliente() { return cliente; }
    public String getEmail() { return email; }
    public double getValor() { return valor; }
}

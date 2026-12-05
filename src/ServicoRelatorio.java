/** RECEIVER — sabe de fato como gerar o relatório de vendas (tarefa demorada). */
public class ServicoRelatorio {
    private final RegistroDeVendas registro;

    public ServicoRelatorio(RegistroDeVendas registro) {
        this.registro = registro;
    }

    public void gerar() {
        Console.pausa(3000); // simula consultas pesadas ao banco
        Console.log("   Relatório: " + registro.resumo());
    }
}

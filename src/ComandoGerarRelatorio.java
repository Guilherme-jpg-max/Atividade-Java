/** CONCRETE COMMAND — a tarefa demorada (3 s). */
public class ComandoGerarRelatorio implements Comando {
    private final ServicoRelatorio servico;

    public ComandoGerarRelatorio(ServicoRelatorio servico) {
        this.servico = servico;
    }

    @Override
    public String getNome() {
        return "GerarRelatorio";
    }

    @Override
    public void executar() {
        servico.gerar();
    }
}

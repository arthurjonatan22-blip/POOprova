package clinica;

public class Medico extends Pessoa {
    private String especificacao;

    // Construtor: chama o construtor de pessoa, que guarda e valida nome, telefone e CPF
    public Medico(String nome, String telefone, String cpf, String especificacao) {
        super(nome, telefone, cpf);
        setEspecificacao(especificacao);
    }
    public String getEspecificacao() {
        return especificacao;
    }
    public void setEspecificacao(String especificacao) {
        if (especificacao == null) {
            throw new IllegalArgumentException("especificacao e obrigatoria.");
        }
        this.especificacao = especificacao;
    }
    // Sobrescreve o dados de pessoa: mostra tambem a especificacao
    @Override
    public String Dados() {
        return super.Dados() + " | especificacao: " + especificacao;
    }
}

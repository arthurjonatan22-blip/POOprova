package clinica;


// Paciente herda extends de pessoa: já tem nome, telefone e CPF e acrescenta o plano de saude
public class Paciente extends Pessoa {
    private boolean planoSaude;

    // Construtor: chama o construtor de pessoa, que guarda e valida nome, telefone e CPF
    public Paciente(String nome, String telefone, String cpf, boolean planoSaude) {
        super(nome, telefone, cpf);
        setPlanoSaude(planoSaude);
    }
    public boolean getPlanoSaude() {
        return planoSaude;
    }

    // Setter do plano de saude (nao precisa validar: boolean so pode ser true ou false)
    public void setPlanoSaude(boolean planoSaude) {
        this.planoSaude = planoSaude;
    }
    // Sobrescreve o Dados de pessoa: mostra tambem o plano de saude
    @Override
    public String Dados() {
        String plano;
        if (planoSaude) {
            plano = "sim";
        } else {
            plano = "nao";
        }
        return super.Dados() + " | plano de saude: " + plano;
    }
}

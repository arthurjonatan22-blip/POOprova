package clinica;

// Classemae: guarda os dados que todo paciente e todo medico tem em comum
// Paciente e medico herdam desta classe
public class Pessoa {
        private String nome;
        private String telefone;
        private String cpf;

    // Getter: apenas devolve o nome
        public String getNome() {
            return nome;
        }
    // Setter: altera o nome, e antes valida
        public void setNome(String nome) {
            if (nome == null) {
                throw new IllegalArgumentException("o campo nome e obrigatorio.");
            }
            this.nome = nome;
        }

        public String getTelefoneelefone() {
            return telefone;
        }
        public void setTelefone(String telefone) {
            if (telefone == null) {
                throw new IllegalArgumentException("o campo telefone e obrigatorio.");
            }
            this.telefone = telefone;
        }

        public String getcpf() {
            return cpf;
        }
        public void setcpf(String cpf) {
            if (cpf == null) {
                throw new IllegalArgumentException("o campo CPF e obrigatorio.");
            }
            this.cpf = cpf;
        }

    // Construtor: usa os setters para validar ja na criacao do objeto
        public Pessoa(String nome, String telefone, String cpf){
            setNome(nome);
            setTelefone(telefone);
            setcpf(cpf);
        }
        public String Dados() {
            return "nome: " + nome + " | tel: " + telefone + " | CPF: " + cpf;
        }
}

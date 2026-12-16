package clinica;

// Classe so com metodos de validacao
// static = da para chamar sem criar objeto
public class Validador {

    // Texto valido: nao e null e nao esta vazio (nem so espacos)
    public static boolean textoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    // CPF valido
    public static boolean cpfValido(String cpf) {
        return cpf != null && cpf.length() == 11 && soTemNumeros(cpf);
    }

    // Telefone valido
    public static boolean telefoneValido(String telefone) {
        return telefone != null
                && (telefone.length() == 10 || telefone.length() == 11)
                && soTemNumeros(telefone);
    }

    // Confere letra por letra se tudo e numero
    private static boolean soTemNumeros(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}

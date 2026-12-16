package clinica;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;

// Classe central: guarda as listas e tem as regras do sistema
public class Clinica {

    // HashMap: a "chave" e o CPF, o "valor" e o objeto. facilita buscar por CPF
    private HashMap<String, Paciente> pacientes = new HashMap<>();
    private HashMap<String, Medico> medicos = new HashMap<>();
    // ArrayList: lista de consultas, na ordem em que foram agendadas
    private ArrayList<Consulta> consultas = new ArrayList<>();

    // PACIENTES

    public void cadastrarPaciente(Paciente paciente) {
        if (pacientes.containsKey(paciente.getcpf())) {
            throw new IllegalArgumentException("ja existe um paciente com esse CPF");
        }
        pacientes.put(paciente.getcpf(), paciente);
    }

    public Paciente buscarPaciente(String cpf) {
        Paciente paciente = pacientes.get(cpf);
        if (paciente == null) {
            throw new IllegalArgumentException("paciente nao encontrado.");
        }
        return paciente;
    }

    public void excluirPaciente(String cpf) {
        buscarPaciente(cpf);
        for (Consulta c : consultas) {
            if (c.getPaciente().getcpf().equals(cpf)) {
                throw new IllegalArgumentException("o paciente tem consulta agendada. cancele a consulta antes de excluir.");
            }
        }
        pacientes.remove(cpf);
    }

    public ArrayList<Paciente> listarPacientes() {
        return new ArrayList<>(pacientes.values());
    }

    // MEDICOS

    public void cadastrarMedico(Medico medico) {
        if (medicos.containsKey(medico.getcpf())) {
            throw new IllegalArgumentException("ja existe um medico com esse CPF.");
        }
        medicos.put(medico.getcpf(), medico);
    }

    public Medico buscarMedico(String cpf) {
        Medico medico = medicos.get(cpf);
        if (medico == null) {
            throw new IllegalArgumentException("medico nao encontrado.");
        }
        return medico;
    }

    public void excluirMedico(String cpf) {
        buscarMedico(cpf);
        for (Consulta c : consultas) {
            if (c.getMedico().getcpf().equals(cpf)) {
                throw new IllegalArgumentException("o medico tem consulta agendada. cancele a consulta antes de excluir.");
            }
        }
        medicos.remove(cpf);
    }

    public ArrayList<Medico> listarMedicos() {
        return new ArrayList<>(medicos.values());
    }

    // CONSULTAS

    public void agendarConsulta(String cpfPaciente, String cpfMedico, HorarioConsulta horario) {
        Paciente paciente = buscarPaciente(cpfPaciente);
        Medico medico = buscarMedico(cpfMedico);
        validarHorario(medico, horario);
        Consulta consulta = new Consulta(paciente, medico, horario);
        consultas.add(consulta);
    }

    public void remarcarConsulta(int numero, HorarioConsulta novoHorario) {
        Consulta consulta = buscarConsulta(numero);
        validarHorario(consulta.getMedico(), novoHorario);
        consulta.setHorario(novoHorario);
    }

    public void cancelarConsulta(int numero) {
        buscarConsulta(numero);
        consultas.remove(numero - 1);
    }

    public ArrayList<Consulta> listarConsultas() {
        return new ArrayList<>(consultas);
    }

    private Consulta buscarConsulta(int numero) {
        if (numero < 1 || numero > consultas.size()) {
            throw new IllegalArgumentException("consulta nao encontrada.");
        }
        return consultas.get(numero - 1);
    }

    // Regras para um horario ser aceito
    private void validarHorario(Medico medico, HorarioConsulta horario) {
        if (horario.data().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("nao e possivel marcar consulta em uma data que ja passou.");
        }
        if (medicoOcupado(medico, horario)) {
            throw new IllegalArgumentException("o medico ja tem consulta nesse horario.");
        }
    }

    // Percorre as consultas e ve se o medico ja tem uma no mesmo horario
    // O equals do record compara data e hora automaticamente
    private boolean medicoOcupado(Medico medico, HorarioConsulta horario) {
        for (Consulta c : consultas) {
            if (c.getMedico().getcpf().equals(medico.getcpf()) && c.getHorario().equals(horario)) {
                return true;
            }
        }
        return false;
    }

    // RELATORIOS

    // Consultas de um medico especifico
    public ArrayList<Consulta> consultasDoMedico(String cpfMedico) {
        buscarMedico(cpfMedico);
        ArrayList<Consulta> resultado = new ArrayList<>();
        for (Consulta c : consultas) {
            if (c.getMedico().getcpf().equals(cpfMedico)) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    // Horarios livres de um medico em um dia
    public ArrayList<LocalTime> horariosDisponiveis(String cpfMedico, LocalDate data) {
        Medico medico = buscarMedico(cpfMedico);
        ArrayList<LocalTime> livres = new ArrayList<>();
        for (int h = 8; h <= 17; h++) {
            LocalTime hora = LocalTime.of(h, 0);
            HorarioConsulta horario = new HorarioConsulta(data, hora);
            if (!medicoOcupado(medico, horario)) {
                livres.add(hora);
            }
        }
        return livres;
    }

    // Lista de lembrete: cada consulta e um lembrete
    public ArrayList<Lembrete> listarLembretes() {
        ArrayList<Lembrete> lembretes = new ArrayList<>();
        for (Consulta c : consultas) {
            lembretes.add(c);
        }
        return lembretes;
    }

    // Lista de pessoa com pacientes e medicos juntos
    public ArrayList<Pessoa> listarPessoas() {
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        for (Paciente p : pacientes.values()) {
            pessoas.add(p);
        }
        for (Medico m : medicos.values()) {
            pessoas.add(m);
        }
        return pessoas;
    }
}

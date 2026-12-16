package clinica;

// Consulta implementa a interface lembrete, por isso precisa ter o metodo gerarLembrete
public class Consulta implements Lembrete {
    private Paciente paciente;
    private Medico medico;
    private HorarioConsulta horario;

    // Construtor: usa os setters para validar os tres dados na criacao da consulta
    public Consulta(Paciente paciente, Medico medico, HorarioConsulta horario) {
        setPaciente(paciente);
        setMedico(medico);
        setHorario(horario);
    }

    public Paciente getPaciente() {
        return paciente;
    }
    public void setPaciente(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("paciente e obrigatorio.");
        }
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }
    public void setMedico(Medico medico) {
        if (medico == null) {
            throw new IllegalArgumentException("medico e obrigatorio.");
        }
        this.medico = medico;
    }

    public HorarioConsulta getHorario() {
        return horario;
    }
    public void setHorario(HorarioConsulta horario) {
        if (horario == null) {
            throw new IllegalArgumentException("horario e obrigatorio.");
        }
        this.horario = horario;
    }

    // Monta o texto com os dados da consulta
    public String Dados() {
        return "paciente: " + paciente.getNome()
                + " | medico: " + medico.getNome()
                + " | data: " + horario.data()
                + " | hora: " + horario.hora();
    }

    @Override
    public String gerarLembrete() {
        return "LEMBRETE: " + paciente.getNome() + ", voce tem consulta com "
                + medico.getNome() + " (" + medico.getEspecificacao() + ")"
                + " no dia " + horario.data() + " as " + horario.hora();
    }
}

package App;

import clinica.Clinica;
import clinica.Consulta;
import clinica.HorarioConsulta;
import clinica.Lembrete;
import clinica.Medico;
import clinica.Paciente;
import clinica.Pessoa;
import clinica.Validador;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

// Interface de usuario via console: mostra o menu, le o teclado e chama a clinica
public class Menu {
    private Clinica clinica = new Clinica();
    private Scanner teclado = new Scanner(System.in);

    // MENU PRINCIPAL

    public void iniciar() {
        int opcao = -1;
        while (opcao != 0) {
            mostrarMenu();
            opcao = lerInteiro("escolha uma opcao: ");
            try {
                switch (opcao) {
                    case 1: cadastrarPaciente(); break;
                    case 2: listarPacientes(); break;
                    case 3: buscarPaciente(); break;
                    case 4: editarPaciente(); break;
                    case 5: excluirPaciente(); break;
                    case 6: cadastrarMedico(); break;
                    case 7: listarMedicos(); break;
                    case 8: buscarMedico(); break;
                    case 9: editarMedico(); break;
                    case 10: excluirMedico(); break;
                    case 11: agendarConsulta(); break;
                    case 12: listarConsultas(); break;
                    case 13: remarcarConsulta(); break;
                    case 14: cancelarConsulta(); break;
                    case 15: consultasDoMedico(); break;
                    case 16: horariosDisponiveis(); break;
                    case 17: mostrarLembretes(); break;
                    case 18: listarTodasAsPessoas(); break;
                    case 0: System.out.println("encerrando o sistema. ate logo!"); break;
                    default: System.out.println("opcao invalida.");
                }
            } catch (IllegalArgumentException e) {
                // Qualquer erro das regras vem para ca e o programa continua
                System.out.println("ERRO: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private void mostrarMenu() {
        System.out.println("===== CLINICA - AGENDAMENTO DE CONSULTAS =====");
        System.out.println("--- PACIENTES ---");
        System.out.println("1 - cadastrar paciente");
        System.out.println("2 - listar pacientes");
        System.out.println("3 - buscar paciente por CPF");
        System.out.println("4 - editar paciente");
        System.out.println("5 - excluir paciente");
        System.out.println("--- MEDICOS ---");
        System.out.println("6 - cadastrar medico");
        System.out.println("7 - listar medicos");
        System.out.println("8 - buscar medico por CPF");
        System.out.println("9 - editar medico");
        System.out.println("10 - excluir medico");
        System.out.println("--- CONSULTAS ---");
        System.out.println("11 - agendar consulta");
        System.out.println("12 - listar consultas");
        System.out.println("13 - remarcar consulta");
        System.out.println("14 - cancelar consulta");
        System.out.println("--- RELATORIOS ---");
        System.out.println("15 - consultas de um medico");
        System.out.println("16 - horarios disponiveis de um medico");
        System.out.println("17 - lembretes das consultas");
        System.out.println("18 - listar todas as pessoas");
        System.out.println("0 - sair");
    }

    // PACIENTES

    private void cadastrarPaciente() {
        String nome = lerTexto("nome: ");
        String telefone = lerTelefone("telefone (com DDD, so numeros): ");
        String cpf = lerCpf("CPF (11 numeros): ");
        boolean plano = lerSimNao("tem plano de saude? (s/n): ");
        Paciente paciente = new Paciente(nome, telefone, cpf, plano);
        clinica.cadastrarPaciente(paciente);
        System.out.println("paciente cadastrado com sucesso!");
    }

    private void listarPacientes() {
        ArrayList<Paciente> lista = clinica.listarPacientes();
        if (lista.isEmpty()) {
            System.out.println("nenhum paciente cadastrado.");
        }
        for (Paciente p : lista) {
            System.out.println(p.Dados());
        }
    }

    private void buscarPaciente() {
        String cpf = lerCpf("CPF do paciente: ");
        Paciente paciente = clinica.buscarPaciente(cpf);
        System.out.println(paciente.Dados());
    }

    private void editarPaciente() {
        String cpf = lerCpf("CPF do paciente que deseja editar: ");
        Paciente paciente = clinica.buscarPaciente(cpf);
        System.out.println("atual: " + paciente.Dados());
        System.out.println("digite os novos dados (o CPF nao pode ser alterado):");
        paciente.setNome(lerTexto("novo nome: "));
        paciente.setTelefone(lerTelefone("novo telefone: "));
        paciente.setPlanoSaude(lerSimNao("tem plano de saude? (s/n): "));
        System.out.println("paciente atualizado com sucesso!");
    }

    private void excluirPaciente() {
        String cpf = lerCpf("CPF do paciente que deseja excluir: ");
        clinica.excluirPaciente(cpf);
        System.out.println("paciente excluido com sucesso!");
    }

    // MEDICOS

    private void cadastrarMedico() {
        String nome = lerTexto("nome: ");
        String telefone = lerTelefone("telefone (com DDD, so numeros): ");
        String cpf = lerCpf("CPF (11 numeros): ");
        String especialidade = lerTexto("especialidade: ");
        Medico medico = new Medico(nome, telefone, cpf, especialidade);
        clinica.cadastrarMedico(medico);
        System.out.println("medico cadastrado com sucesso!");
    }

    private void listarMedicos() {
        ArrayList<Medico> lista = clinica.listarMedicos();
        if (lista.isEmpty()) {
            System.out.println("nenhum medico cadastrado.");
        }
        for (Medico m : lista) {
            System.out.println(m.Dados());
        }
    }

    private void buscarMedico() {
        String cpf = lerCpf("CPF do medico: ");
        Medico medico = clinica.buscarMedico(cpf);
        System.out.println(medico.Dados());
    }

    private void editarMedico() {
        String cpf = lerCpf("CPF do medico que deseja editar: ");
        Medico medico = clinica.buscarMedico(cpf);
        System.out.println("atual: " + medico.Dados());
        System.out.println("digite os novos dados (o CPF nao pode ser alterado):");
        medico.setNome(lerTexto("novo nome: "));
        medico.setTelefone(lerTelefone("novo telefone: "));
        medico.setEspecificacao(lerTexto("nova especialidade: "));
        System.out.println("medico atualizado com sucesso!");
    }

    private void excluirMedico() {
        String cpf = lerCpf("CPF do medico que deseja excluir: ");
        clinica.excluirMedico(cpf);
        System.out.println("medico excluido com sucesso!");
    }

    // CONSULTAS

    private void agendarConsulta() {
        String cpfPaciente = lerCpf("CPF do paciente: ");
        String cpfMedico = lerCpf("CPF do medico: ");
        System.out.println("data da consulta: ");
        LocalDate data = lerData();
        System.out.println("hora da consulta: ");
        LocalTime hora = lerHora();
        HorarioConsulta horario = new HorarioConsulta(data, hora);
        clinica.agendarConsulta(cpfPaciente, cpfMedico, horario);
        System.out.println("consulta agendada com sucesso!");
    }

    private void listarConsultas() {
        ArrayList<Consulta> lista = clinica.listarConsultas();
        if (lista.isEmpty()) {
            System.out.println("nenhuma consulta agendada.");
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + " - " + lista.get(i).Dados());
        }
    }

    private void remarcarConsulta() {
        listarConsultas();
        int numero = lerInteiro("numero da consulta que deseja remarcar: ");
        System.out.println("nova data: ");
        LocalDate data = lerData();
        System.out.println("nova hora: ");
        LocalTime hora = lerHora();
        clinica.remarcarConsulta(numero, new HorarioConsulta(data, hora));
        System.out.println("consulta remarcada com sucesso!");
    }

    private void cancelarConsulta() {
        listarConsultas();
        int numero = lerInteiro("numero da consulta que deseja cancelar: ");
        clinica.cancelarConsulta(numero);
        System.out.println("consulta cancelada com sucesso!");
    }

    // RELATORIOS

    private void consultasDoMedico() {
        String cpf = lerCpf("CPF do medico: ");
        ArrayList<Consulta> lista = clinica.consultasDoMedico(cpf);
        if (lista.isEmpty()) {
            System.out.println("esse medico nao tem consultas.");
        }
        for (Consulta c : lista) {
            System.out.println(c.Dados());
        }
    }

    private void horariosDisponiveis() {
        String cpf = lerCpf("CPF do medico: ");
        System.out.println("data que deseja consultar: ");
        LocalDate data = lerData();
        ArrayList<LocalTime> livres = clinica.horariosDisponiveis(cpf, data);
        if (livres.isEmpty()) {
            System.out.println("nao ha horarios livres nesse dia.");
        } else {
            System.out.println("horarios livres em " + data + ":");
        }
        for (LocalTime hora : livres) {
            System.out.println(hora);
        }
    }

    private void mostrarLembretes() {
        ArrayList<Lembrete> lembretes = clinica.listarLembretes();
        if (lembretes.isEmpty()) {
            System.out.println("nenhum lembrete: nao ha consultas agendadas.");
        }
        for (Lembrete l : lembretes) {
            System.out.println(l.gerarLembrete());
        }
    }

    private void listarTodasAsPessoas() {
        ArrayList<Pessoa> pessoas = clinica.listarPessoas();
        if (pessoas.isEmpty()) {
            System.out.println("nenhuma pessoa cadastrada.");
        }
        for (Pessoa p : pessoas) {
            // Polimorfismo: cada objeto executa o Dados da sua propria classe
            System.out.println(p.Dados());
        }
    }

    // LEITURA E VALIDACAO
    // Cada metodo repete a pergunta ate o usuario digitar algo valido

    private int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = teclado.nextLine();
            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                System.out.println("digite apenas numeros.");
            }
        }
    }

    private String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = teclado.nextLine();
            if (Validador.textoValido(texto)) {
                return texto.trim();
            }
            System.out.println("esse campo nao pode ficar vazio.");
        }
    }

    private String lerCpf(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String cpf = teclado.nextLine().trim();
            if (Validador.cpfValido(cpf)) {
                return cpf;
            }
            System.out.println("CPF invalido. digite 11 numeros, sem pontos nem tracos.");
        }
    }

    private String lerTelefone(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String telefone = teclado.nextLine().trim();
            if (Validador.telefoneValido(telefone)) {
                return telefone;
            }
            System.out.println("telefone invalido. digite 10 ou 11 numeros (com DDD).");
        }
    }

    private boolean lerSimNao(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String resposta = teclado.nextLine().trim().toLowerCase();
            if (resposta.equals("s")) {
                return true;
            }
            if (resposta.equals("n")) {
                return false;
            }
            System.out.println("digite s para sim ou n para nao.");
        }
    }

    private LocalDate lerData() {
        while (true) {
            int dia = lerInteiro("  dia: ");
            int mes = lerInteiro("  mes: ");
            int ano = lerInteiro("  ano: ");
            try {
                return LocalDate.of(ano, mes, dia);
            } catch (DateTimeException e) {
                System.out.println("data invalida. tente de novo.");
            }
        }
    }

    private LocalTime lerHora() {
        while (true) {
            int hora = lerInteiro("  hora (0-23): ");
            int minuto = lerInteiro("  minuto (0-59): ");
            try {
                return LocalTime.of(hora, minuto);
            } catch (DateTimeException e) {
                System.out.println("hora invalida. tente de novo.");
            }
        }
    }
}

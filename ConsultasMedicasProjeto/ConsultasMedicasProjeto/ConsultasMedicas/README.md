# Projeto de POO
## Sistema de Agendamento de Consultas Médicas

Projeto de Programação Orientada a Objetos  
integrantes Lunna Sambugaro; Arthur Jonatan 
Disciplina: Programação Orientada a Objetos
Curso: Rede de Computadores
Professor: Lucena

## Descrição

Sistema de console para uma clínica médica. Ele permite cadastrar pacientes e médicos, agendar consultas sem conflito de horário, consultar os horários livres de cada médico e gerar lembretes das consultas agendadas.
Os dados ficam guardados em memória: ao fechar o programa, eles são apagados.

## Funcionalidades

**Pacientes e médicos** (o mesmo conjunto de operações para cada um)
- Cadastrar
- Listar
- Buscar por CPF
- Editar
- Excluir

**Consultas**
- Agendar (escolhendo paciente, médico, data e hora)
- Listar
- Remarcar
- Cancelar

**Relatórios e listagens**
- Consultas de um médico
- Horários disponíveis de um médico em uma data (de hora em hora, das 8h às 17h)
- Lembretes das consultas agendadas
- Lista de todas as pessoas (pacientes e médicos juntos)

## Regras do sistema

- Não é possível cadastrar dois pacientes (ou dois médicos) com o mesmo CPF.
- Um médico não pode ter duas consultas na mesma data e hora.
- Não é possível agendar ou remarcar uma consulta para uma data que já passou.
- Não é possível excluir um paciente ou médico que tenha consulta agendada.

## Validação de dados

As entradas do usuário são validadas no console. Se o dado for inválido, o sistema pergunta de novo.

- Textos (nome, especialidade) não podem ficar vazios.
- CPF deve ter 11 números (versão simples: não calcula os dígitos verificadores).
- Telefone deve ter 10 ou 11 números (com DDD).
- Data e hora devem existir de verdade (por exemplo: 31/02 é recusado).
- Onde se espera um número, letras são recusadas.

## Conceitos de POO utilizados

| Conceito | Onde está no código |
|---|---|
| Classes e objetos | `Pessoa`, `Paciente`, `Medico`, `Consulta`, `Clinica`, `Menu` |
| Record | `HorarioConsulta` (data e hora, com validação no construtor) |
| Encapsulamento | Atributos `private` com getters e setters (`Pessoa`, `Paciente`, `Medico`, `Consulta`) |
| Herança | `Paciente` e `Medico` herdam de `Pessoa` |
| Polimorfismo | `Dados()` sobrescrito em `Paciente` e `Medico` (`@Override`) |
| Interface | `Lembrete`, implementada por `Consulta` |
| Coleções | `HashMap` (pacientes e médicos, chave = CPF) e `ArrayList` (consultas e listagens) |
| Exceções | `IllegalArgumentException` nas regras do sistema, com `try/catch` no `Menu` |
| Validação de dados | Classe `Validador` e métodos `ler...` do `Menu` |
| Interface de console | Classe `Menu` (`Scanner`, `while` e `switch`) |
| Pacotes | `clinica` (entidades e regras) e `app` (menu e execução) |

## Estrutura do projeto

```
ConsultasMedicas/
└── src/
    ├── app/
    │   ├── Main.java
    │   └── Menu.java
    └── clinica/
        ├── Clinica.java
        ├── Consulta.java
        ├── HorarioConsulta.java   (record)
        ├── Lembrete.java          (interface)
        ├── Medico.java
        ├── Paciente.java
        ├── Pessoa.java
        └── Validador.java
```

## Como executar

**Requisito:** JDK 16 ou superior (necessário para usar `record`).

**No IntelliJ IDEA**
1. Abra o projeto `ConsultasMedicas`.
2. Abra o arquivo `src/app/Main.java`.
3. Clique no botão ▶ verde ao lado do método `main`.

**Pelo terminal** (dentro da pasta do projeto)
```
javac -d out src/clinica/*.java src/app/*.java
java -cp out app.Main
```

## Como usar

Ao iniciar, o programa mostra um menu numerado. Digite o número da opção e siga as perguntas. Um roteiro rápido para testar:

1. Cadastre um paciente (opção 1) e um médico (opção 6).
2. Agende uma consulta (opção 11) informando o CPF dos dois, a data e a hora.
3. Veja os horários livres do médico (opção 16) e os lembretes (opção 17).
4. Tente agendar outra consulta no mesmo horário: o sistema mostra um erro e continua funcionando.

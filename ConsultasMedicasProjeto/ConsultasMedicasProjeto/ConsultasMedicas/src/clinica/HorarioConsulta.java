package clinica;

// Classes do Java usadas para guardar hora e data
import java.time.LocalTime;
import java.time.LocalDate;

// Record: guarda data e hora de uma consulta
// E usado para dados que nao mudam depois de criados
public record HorarioConsulta(LocalDate data, LocalTime hora) {
    // Construtor compacto: roda sempre que um HorarioConsulta e criado e valida os dados
    public HorarioConsulta {
        if (data == null || hora == null){
            throw new IllegalArgumentException("sao exigidas data e hora.");
        }
    }
}

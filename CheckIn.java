import java.time.LocalDateTime;

public class CheckIn {
    private int id;
    private Aluno aluno;
    private LocalDateTime dataHora;

    public CheckIn(int id, Aluno aluno) {
        this.id = id;
        this.aluno = aluno;
        this.dataHora = LocalDateTime.now();
    }

    int getId(){
        return id;
    }

    Aluno getAluno(){
        return aluno;
    }

    LocalDateTime getDataHora(){
        return dataHora;
    }

    public String toString(){
        return "Aluno: " + aluno + " // Horario: " +  dataHora;

    }
}

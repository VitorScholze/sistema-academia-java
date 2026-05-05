import java.util.ArrayList;
import java.util.List;

public class Treino {
    private int id;
    private String nome;
    private String descricao;
    private Instrutor instrutor;
    private List<String> listaExercicios;

    private static int cont = 0;

    public Treino(String nome, String descricao){
        this.id = cont ++;
        this.nome = nome;
        this.descricao = descricao;
        this.listaExercicios = new ArrayList<>();
    }

    int getId(){
        return id;
    }

    String getNome(){
        return nome;
    }

    String getDescricao(){
        return descricao;
    }

    List<String> getListaDeExercicios(){
        return new ArrayList<>(listaExercicios);
    }

    Instrutor getInstrutor(){
        return instrutor;
    }

    void adicionarExercicio(String exercicio){
        listaExercicios.add(descricao);
    }

    void setInstrutor(Instrutor instrutor){
        this.instrutor = instrutor;
    }

    boolean temInstrutor(){
    return instrutor != null;
        
    }

    public String toString(){
        return "Nome: " + nome + "// Instrutor: " + instrutor;
    }
}

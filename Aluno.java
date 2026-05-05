import java.util.ArrayList;
import java.util.List;

public class Aluno {
    
    private int id;
    private String nome;
    private int idade;
    private Plano plano;
    private List<Treino> listaTreinos;
    private boolean ativo;

    private static int cont = 0;
   


    public Aluno(String nome, int idade) {
        this.id = cont++;
        this.nome = nome;
        this.idade = idade;
        this.listaTreinos = new ArrayList<>();
        this.ativo = true;
    }


    void ativar(){
        if(!ativo){
            ativo = true;
        }
    }

    void desativar(){
        if(ativo){
            ativo = false;
        }
    }

    boolean getAtivo(){
        return ativo;
    }

    int getId(){
        return id;
    }

    String getNome(){
        return nome;
    }

    void setPlano(Plano plano){
        this.plano = plano;
    }

    Plano getPlano(){
        return plano;
    }

    List<Treino> getListaTreinos(){
        return new ArrayList<>(listaTreinos);
    }

    int getIdade(){
        return idade;
    }

    boolean temPlano(){
       return plano != null;

    }

    void adicionarTreino(Treino treino){
        if(treino != null){
            listaTreinos.add(treino);
        }
    }


    public String toString(){
        return "Nome: " + nome + "// Idade: " + idade;
    }
}



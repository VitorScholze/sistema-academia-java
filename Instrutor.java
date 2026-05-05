public class Instrutor {
    private int id;
    private String nome;
    private String especialidade;
    private static int cont = 0;

    public Instrutor(String nome, String especialidade) {
        this.id = cont ++;
        this.nome = nome;
        this.especialidade = especialidade;
    }

    int getId(){
        return id;
    }

    String getNome(){
        return nome;
    }

    String getEspecialidade(){
        return especialidade;
    }

    public String toString(){
        return "Nome: " + nome + "// Especialidade: " + especialidade;

    }
}

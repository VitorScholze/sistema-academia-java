public class Plano {
    private int id;
    private String nome;
    private double valor;
    private int duracaoEmDias;

    private static int cont = 0;

    public Plano(String nome, double valor, int duracaoEmDias) {
        this.id = cont++;
        this.nome = nome;
        this.valor = valor;
        this.duracaoEmDias = duracaoEmDias;
    }

    int getId(){
        return id;
    }

    String getNome(){
        return nome;
    }

    double getValor(){
        return valor;
    }

    int getDuracaoDias(){
        return duracaoEmDias;
    }

    public String toString(){
        return "Nome: " + nome + "// Valor: " + valor + "// Duracao em dias:" + duracaoEmDias;
    }
}
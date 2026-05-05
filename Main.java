import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Academia academia = new Academia();
        int op;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Criar plano");
            System.out.println("3 - Atribuir plano");
            System.out.println("4 - Criar treino");
            System.out.println("5 - Atribuir treino");
            System.out.println("6 - Adicionar exercicio");
            System.out.println("7 - Cadastrar instrutor");
            System.out.println("8 - Atribuir instrutor");
            System.out.println("9 - Realizar check-in");
            System.out.println("10 - Check-ins hoje");
            System.out.println("11 - Aluno mais frequente");
            System.out.println("0 - Sair");

            op = sc.nextInt();
            sc.nextLine();

            switch(op){

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();

                    if(academia.cadastrarAluno(nome, idade)){
                        System.out.println("Aluno cadastrado com sucesso!");
                    } else {
                        System.out.println("Erro ao cadastrar aluno.");
                    }
                    break;

                case 2:
                    System.out.print("Nome do plano: ");
                    String nomePlano = sc.nextLine();

                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();

                    System.out.print("Duracao: ");
                    int duracao = sc.nextInt();

                    if(academia.criarPlano(nomePlano, valor, duracao)){
                        System.out.println("Plano criado com sucesso!");
                    } else {
                        System.out.println("Erro ao criar plano.");
                    }
                    break;

                case 3:
                    System.out.print("ID do aluno: ");
                    int alunoId = sc.nextInt();

                    System.out.print("ID do plano: ");
                    int planoId = sc.nextInt();

                    if(academia.atribuirPlano(alunoId, planoId)){
                        System.out.println("Plano atribuido!");
                    } else {
                        System.out.println("Erro ao atribuir plano.");
                    }
                    break;

                case 4:
                    System.out.print("Nome do treino: ");
                    String nomeTreino = sc.nextLine();

                    System.out.print("Descricao: ");
                    String desc = sc.nextLine();

                    if(academia.criarTreino(nomeTreino, desc)){
                        System.out.println("Treino criado!");
                    } else {
                        System.out.println("Erro ao criar treino.");
                    }
                    break;

                case 5:
                    System.out.print("ID do aluno: ");
                    int aId = sc.nextInt();

                    System.out.print("ID do treino: ");
                    int tId = sc.nextInt();

                    if(academia.atribuirTreino(aId, tId)){
                        System.out.println("Treino atribuido!");
                    } else {
                        System.out.println("Erro ao atribuir treino.");
                    }
                    break;

                case 6:
                    System.out.print("ID do treino: ");
                    int treinoId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Exercicio: ");
                    String exercicio = sc.nextLine();

                    if(academia.adicionarExercicio(treinoId, exercicio)){
                        System.out.println("Exercicio adicionado!");
                    } else {
                        System.out.println("Erro ao adicionar exercicio.");
                    }
                    break;

                case 7:
                    System.out.print("Nome: ");
                    String nomeInst = sc.nextLine();

                    System.out.print("Especialidade: ");
                    String esp = sc.nextLine();

                    if(academia.cadastrarInstrutor(nomeInst, esp)){
                        System.out.println("Instrutor cadastrado!");
                    } else {
                        System.out.println("Erro ao cadastrar instrutor.");
                    }
                    break;

                case 8:
                    System.out.print("ID do treino: ");
                    int trId = sc.nextInt();

                    System.out.print("ID do instrutor: ");
                    int instId = sc.nextInt();

                    if(academia.atribuirInstrutor(trId, instId)){
                        System.out.println("Instrutor atribuido!");
                    } else {
                        System.out.println("Erro ao atribuir instrutor.");
                    }
                    break;

                case 9:
                    System.out.print("ID do aluno: ");
                    int idCheck = sc.nextInt();

                    if(academia.realizarCheckIn(idCheck)){
                        System.out.println("Check-in realizado!");
                    } else {
                        System.out.println("Erro no check-in.");
                    }
                    break;

                case 10:
                    System.out.println("Check-ins hoje: " + academia.contarCheckInsHoje());
                    break;

                case 11:
                    Aluno mais = academia.alunoMaisFrequente();

                    if(mais != null){
                        System.out.println("Aluno mais frequente: " + mais.getNome());
                    } else {
                        System.out.println("Nenhum check-in registrado.");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while(op != 0);

        sc.close();
    }
}
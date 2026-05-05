import java.util.ArrayList;
import java.util.List;

public class Academia {
    private List<Aluno> listaAlunos = new ArrayList<>();
    private List<Plano> listaPlanos = new ArrayList<>();
    private List<Instrutor> listaInstrutores = new ArrayList<>();
    private List<Treino> listaTreinos = new ArrayList<>();
    private List<CheckIn> listaCheckIns = new ArrayList<>();

public List<Aluno> getListaAlunos() {
    return listaAlunos; }

public List<Plano> getListaPlanos() {
    return listaPlanos; }

public List<Instrutor> getListaInstrutores() {
    return listaInstrutores; }

public List<Treino> getListaTreinos() {
    return listaTreinos; }

public List<CheckIn> getListaCheckIns() {
    return listaCheckIns; }


boolean cadastrarAluno(String nome, int idade){
    Aluno aluno = new Aluno(nome, idade);
    listaAlunos.add(aluno);
    return true;
}

Aluno buscarAluno(int id){

    boolean encontrado = false;
    for(Aluno aluno : listaAlunos){
        if(id == aluno.getId()){
            encontrado = true;
            return aluno;
        }
    }
    if(!encontrado){
        System.out.println("Aluno nao encontrado!");
    }
    return null;
}

void listarAlunos(){
    for(Aluno a: listaAlunos){
        System.out.println(a);
    }
}

void removerAluno(int id){

    for(int i = 0; i < listaAlunos.size(); i++){
    if(listaAlunos.get(i).getId() == id){
        listaAlunos.remove(i);
        return;
    }   
}
    System.out.println("Aluno nao encontrado!");
}

Plano buscarPlano(int id){
    for(Plano p: listaPlanos){
        if(p.getId() == id){
            return p;
        }
    }
    return null;
}

void ativarAluno(int id){

    boolean encontrado = false;
    for(Aluno a : listaAlunos){
        if(id == a.getId()){
            a.ativar();
            encontrado = true;
            break;
        }
    }

    if(!encontrado){
        System.out.println("Aluno nao encontrado!");
    }
}


void desativarAluno(int id){
    boolean encontrado = false;
    for(Aluno a : listaAlunos){
        if(id == a.getId()){
            a.desativar();
            encontrado = true;
            break;
        }
    }
    if(!encontrado){
        System.out.println("Aluno nao encontrado");
    }
}


boolean criarPlano(String nome, double valor, int duracao){
    Plano plano = new Plano(nome, valor, duracao);
    listaPlanos.add(plano);
    return true;
}


void listarPlanos(){
    for(Plano p : listaPlanos){
        System.out.println(p);
    }
}


boolean atribuirPlano(int alunoId, int planoId){
    Aluno aluno = buscarAluno(alunoId);
    Plano plano = buscarPlano(planoId);

    if(aluno != null && plano != null){
        aluno.setPlano(plano);
        return true;
    } else {
        System.out.println("Aluno ou plano nao encontrado");
        return false;
    }
}

boolean criarTreino(String nome, String descricao){

    if(nome == null || nome.isEmpty() || descricao == null || descricao.isEmpty()){
    System.out.println("Informacoes invalidas");
    return false;
    }

    Treino treino = new Treino(nome, descricao);
    listaTreinos.add(treino);
    return true;
  
}

Treino buscarTreino(int id){
    boolean encontrado = false;
    for(Treino t : listaTreinos){
        if(id == t.getId()){
            encontrado = true;
            return t;
        }
    }

    if(!encontrado){
        System.out.println("Treino nao encontrado!");
    }

    return null;
}

void listarTreinos(){
    if(listaTreinos.isEmpty()){
        System.out.println("A lista esta vazia");
        return;
    }

    for(Treino t: listaTreinos){
        System.out.println(t);
    }
}


boolean atribuirTreino(int alunoId, int treinoId){
    
    Aluno aluno = buscarAluno(alunoId);
    Treino treino = buscarTreino(treinoId);

    if(aluno == null && treino == null){
         System.out.println("Treino ou aluno nao encontrado!");
         return false;
    }

    if(aluno.getPlano() == null){
        System.out.println("Aluno nao possui plano.");
        return false;
    }

    aluno.adicionarTreino(treino);
    return true;
}

void listarTreinosDoAluno(int alunoId){
    Aluno aluno = buscarAluno(alunoId);

    if(aluno == null){
        System.out.println("Aluno nao encontrado!");
        return;
    }

    if(aluno.getListaTreinos().isEmpty()){
        System.out.println("Aluno nao possui treinos!");
        return;
    }

    for(Treino t : aluno.getListaTreinos()){
        System.out.println(t);
    }
}

boolean cadastrarInstrutor(String nome, String especialidade){
    if((nome.isEmpty() && especialidade.isEmpty()) || (nome.isEmpty() || especialidade.isEmpty())){
        System.out.println("Informacoes Invalidas.");
        return false;
    }

    Instrutor instrutor = new Instrutor( nome, especialidade);
    listaInstrutores.add(instrutor);
    return true;
}

Instrutor buscarInstrutor(int id){
    boolean encontrado = false;
    for(Instrutor i : listaInstrutores){
        if(id == i.getId()){
            encontrado = true;
            return i;
        }
    }
    
    if(!encontrado){
        System.out.println("Instrutor nao encontrado!");
    }
     return null;
}

void listarInstrutores(){
    for(Instrutor i : listaInstrutores){
        System.out.println(i + "\n");
    }

}


boolean atribuirInstrutor(int treinoId, int instrutorId){
    Treino treino = buscarTreino(treinoId);
    Instrutor instrutor = buscarInstrutor(instrutorId);

    if(treino != null && instrutor != null){
        treino.setInstrutor(instrutor);
        System.out.println("Treino atribuido ao Instrutor!");
        return true;
    }else{
        System.out.println("Alguma informacao esta invalida ou vazia!");
        return false;
    }
}


boolean adicionarExercicio(int treinoId, String exercicio){
    Treino treino = buscarTreino(treinoId);

    if(treino != null){
        treino.adicionarExercicio(exercicio);
        return true;
    }else{
        System.out.println("Treino nao encontrado!");
        return false;
    }
    
}


boolean realizarCheckIn(int alunoId){
    Aluno aluno = buscarAluno(alunoId);

    if(aluno == null){
        System.out.println("Aluno nao encontrado!");
        return false;
    }


    if(aluno.getAtivo() == false){
        System.out.println("Aluno nao esta ativo!");
        return false;
    }else{
        CheckIn checkin = new CheckIn(alunoId, aluno);
        listaCheckIns.add(checkin);
        return true;
    }
    
}

void listarCheckIns(){
    if(listaCheckIns.isEmpty()){
        System.out.println("Lista de CheckIn esta vazia!");
        return;
    }

    for(CheckIn c : listaCheckIns){
        System.out.println(c);
    }
}

void listarCheckInsDoAluno(int alunoId){
    Aluno aluno = buscarAluno(alunoId);
    boolean encontrou = false;

    for(CheckIn c : listaCheckIns){
        if(c.getAluno() == aluno){
            System.out.println(c);
            encontrou = true;
    }
}

    if(!encontrou){
        System.out.println("Aluno nao possui CheckIn ainda!");
    }
}



void alunoAtivo(int alunoId){
    Aluno aluno = buscarAluno(alunoId);

    if(aluno.getAtivo() == true){
        System.out.println("Aluno esta ativo!");
    }else{
        System.out.println("Aluno nao esta ativo!");
    }
    
}

void alunoTemPlano(int alunoId){
    Aluno aluno = buscarAluno(alunoId);

    if(aluno == null){
        System.out.println("Aluno nao encontrado!");
        return;
    }

    if(aluno.getPlano() != null){
        System.out.println("Sim este aluno tem plano");
    }else{
        System.out.println("O aluno nao possui plano!");
        return;
    }
}


int contarCheckInsHoje(){
    int contador = 0;

    for(CheckIn c : listaCheckIns){
        if(c.getDataHora().toLocalDate().equals(java.time.LocalDate.now())){
            contador++;
        }
    }

    return contador;
}

Aluno alunoMaisFrequente(){
    Aluno maisFrequente = null;
    int maiorQuantidade = 0;

    for(Aluno a : listaAlunos){
        int contador = 0;

        for(CheckIn c : listaCheckIns){
            if(c.getAluno().getId() == a.getId()){
                contador++;
            }
        }

        if(contador > maiorQuantidade){
            maiorQuantidade = contador;
            maisFrequente = a;
        }
    }

    return maisFrequente;
}

double faturamentoTotal(){
    double total = 0;

    for(Aluno a : listaAlunos){
        if(a.getPlano() != null){
            total += a.getPlano().getValor();
        }
    }

    return total;
}
}
package modelo;

public class Recepcionista extends Funcionario{
    public Recepcionista(String nome, String cpf, String telefone){
        super(nome, cpf, telefone);
    }

    @Override
    public void exibirDados(){
        System.out.println("Recepcionista: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Telefone: " + getTelefone());
    }
}

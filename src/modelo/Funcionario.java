package modelo;

public class Funcionario extends Pessoa{
    public Funcionario(String nome, String cpf, String telefone){
        super(nome, cpf, telefone);
    }
    
    @Override
    public void exibirDados(){
        System.out.println("Funcionario: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Telefone: " + getTelefone());
    }
}

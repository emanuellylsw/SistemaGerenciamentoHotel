package modelo;

public class Gerente extends Funcionario {
    public Gerente(String nome, String cpf, String telefone){
        super(nome, cpf, telefone);
    }    

    @Override
    public void exibirDados(){
        System.out.println("Gerente: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Telefone: " + getTelefone());
    }
} 

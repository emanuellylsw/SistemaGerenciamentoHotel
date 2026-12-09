package modelo;

public class Hospede extends Pessoa {
    public Hospede(String nome, String cpf, String telefone){
        super(nome, cpf, telefone);
    }

    @Override
    public void exibirDados(){
        System.out.println("Hospede: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Telefone: " + getTelefone());
    }
}

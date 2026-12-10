package modelo;

public class Quarto {
    private int numero;
    private String tipo;
    private double valorDiaria;
    private boolean disponivel;

    public Quarto(int numero, String tipo, double valorDiaria){
        this.numero = numero;
        this.tipo = tipo;
        this.valorDiaria = valorDiaria;
        this.disponivel = true;    
    }

    public int getNumero(){
        return numero;
    }

    public void setNumero(int numero){
        this.numero = numero;
    }

    public String getTipo(){
        return tipo;
    }

    public void setTipo(String tipo){
        this.tipo = tipo;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria){
        this.valorDiaria = valorDiaria;
    }

    public boolean isDisponivel(){ 
        return disponivel;
    }

    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }

    public void exibirQuarto(){
        System.out.println("Número: " + numero);
        System.out.println("Tipo: " + tipo);
        System.out.println("Valor da diária: " + valorDiaria);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
    }
}

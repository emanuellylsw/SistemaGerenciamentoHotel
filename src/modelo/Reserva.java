package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {
    private int codigo;
    private Hospede hospede;
    private Quarto quarto;
    private LocalDate dataEntrada;
    private LocalDate dataSaida;
    private double valorTotal;
    private DetalhesReserva detalhes;

    public Reserva(int codigo, Hospede hospede, Quarto quarto, LocalDate dataEntrada, LocalDate dataSaida){
        this.codigo = codigo;
        this.hospede = hospede;
        this.quarto = quarto;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.valorTotal = calcularValorTotal();
        this.detalhes = new DetalhesReserva("Sem observações");
    }

    public double calcularValorTotal(){
        long dias = ChronoUnit.DAYS.between(dataEntrada, dataSaida);
        return dias * quarto.getValorDiaria();
    }

    public int getCodigo(){
        return codigo;
    }

    public void setCodigo(int codigo){
        this.codigo = codigo;
    }

    public Hospede getHospede(){
        return hospede;
    }

    public void setHospede(Hospede hospede){
        this.hospede = hospede;
    }

    public Quarto getQuarto(){
        return quarto;
    }

    public void setQuarto(Quarto quarto){
        this.quarto = quarto;
    }

    public LocalDate getDataEntrada(){
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada){
        this.dataEntrada = dataEntrada;
    }

    public LocalDate getDataSaida(){
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida){
        this.dataSaida = dataSaida;
    }
    public double getValorTotal(){
        return valorTotal;
    }

    public void exibirReserva(){
        System.out.println("Código da reserva: " + codigo);
        System.out.println("Hóspede: " + hospede.getNome());
        System.out.println("Quarto: " + quarto.getNumero());
        System.out.println("Data de entrada: " + dataEntrada);
        System.out.println("Data de saída: " + dataSaida);
        System.out.println("Valor total: " + valorTotal);

    }

    public void exibirDetalhes(){
        System.out.println("Observação: " + detalhes.getObservacao());
    }

}

package modelo;

public class Pagamento {
    private int codigo;
    private Reserva reserva;
    private double valor;
    private String formaPagamento;
    private boolean pago;

    public Pagamento(int codigo, Reserva reserva, String formaPagamento){
        this.codigo = codigo;
        this.reserva = reserva;
        this.valor = reserva.getValorTotal();
        this.formaPagamento = formaPagamento;
        this.pago = false;
    }

    public int getCodigo(){
        return codigo;
    }

    public void setCodigo(int codigo){
        this.codigo = codigo;
    }

    public Reserva getReserva(){
        return reserva;
    }

    public void setReserva(Reserva reserva){
        this.reserva = reserva;
    }

    public double getValor(){
        return valor;
    }

    public String getFormaPagamento(){
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento){
        this.formaPagamento = formaPagamento;
    }

    public boolean isPago(){
        return pago;
    }

    public void setPago(boolean pago){
        this.pago = pago;
    }

    public void registrarPagamento(){
        pago = true;
        System.out.println("Pagamento registrado com sucesso!");
    }

    public void registrarPagamento(String formaPagamento) {
    this.formaPagamento = formaPagamento;
    pago = true;
    System.out.println("Pagamento realizado com sucesso!");
}
}

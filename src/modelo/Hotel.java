
package modelo;

import java.util.ArrayList;

public class Hotel {

    private static Hotel instancia = new Hotel();

    private Hotel() {
    }

    public static Hotel getInstancia() {
        return instancia;
    }

    private ArrayList<Hospede> hospedes = new ArrayList<>();
    private ArrayList<Quarto> quartos = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();
    private ArrayList<Pagamento> pagamentos = new ArrayList<>();

    private int proximoCodigoReserva = 1;

    public void adicionarHospede(Hospede hospede) {
        hospedes.add(hospede);
    }

    public void adicionarQuarto(Quarto quarto) {
        quartos.add(quarto);
    }

    public void adicionarReserva(Reserva reserva) {
        reservas.add(reserva);
        proximoCodigoReserva++;
    }

    public void adicionarPagamento(Pagamento pagamento) {
        pagamentos.add(pagamento);
    }

    public int getProximoCodigoReserva() {
        return proximoCodigoReserva;
    }

    public void listarHospedes() {
        for (Hospede hospede : hospedes) {
            hospede.exibirDados();
        }
    }

    public void listarQuartos() {
        for (Quarto quarto : quartos) {
            quarto.exibirQuarto();
        }
    }

    public void listarReservas() {
        for (Reserva reserva : reservas) {
            reserva.exibirReserva();
        }
    }

    public void listarPagamentos() {
        for (Pagamento pagamento : pagamentos) {
            System.out.println("Reserva: " + pagamento.getCodigo());
            System.out.println("Valor: R$ " + pagamento.getValor());
            System.out.println("Forma de pagamento: " + pagamento.getFormaPagamento());
            System.out.println("Pago: " + (pagamento.isPago() ? "Sim" : "Não"));
        }
    }

    public Hospede buscarHospede(String cpf) {
        for (Hospede hospede : hospedes) {
            if (hospede.getCpf().trim().equals(cpf.trim())) {
                return hospede;
            }
        }

        return null;
    }

    public Quarto buscarQuarto(int numero) {
        for (Quarto quarto : quartos) {
            if (quarto.getNumero() == numero) {
                return quarto;
            }
        }

        return null;
    }

    public Reserva buscarReserva(int codigo) {
        for (Reserva reserva : reservas) {
            if (reserva.getCodigo() == codigo) {
                return reserva;
            }
        }

        return null;
    }
}

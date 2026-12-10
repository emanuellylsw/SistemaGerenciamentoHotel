package modelo;
import java.util.ArrayList;

public class Hotel {
    private static Hotel instancia = new Hotel();
    private Hotel(){

    }

    public static Hotel getInstancia(){
        return instancia;
    }
    
    private ArrayList<Hospede> hospedes =  new ArrayList<>();
    private ArrayList<Quarto> quartos = new ArrayList<>();
    private ArrayList<Reserva> reservas = new ArrayList<>();

    public void adicionarHospede(Hospede hospede){
        hospedes.add(hospede);
    }

    public void adicionarQuarto(Quarto quarto){
        quartos.add(quarto);
    }

    public void adicionarReserva(Reserva reserva){
        reservas.add(reserva);
    }

}

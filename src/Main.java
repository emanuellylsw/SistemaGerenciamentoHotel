import java.time.LocalDate;
import modelo.CalculadoraDesconto;
import modelo.DescontoDezPorCento;
import modelo.DescontoVintePorCento;
import modelo.Funcionario;
import modelo.Gerente;
import modelo.Hospede;
import modelo.Hotel;
import modelo.Pagamento;
import modelo.Pessoa;
import modelo.Quarto;
import modelo.QuartoDuplo;
import modelo.QuartoSimples;
import modelo.Recepcionista;
import modelo.Reserva;
import modelo.Suite;

public class Main {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Hospede("João", "111", "99999-1111");
        Pessoa pessoa2 = new Funcionario("Maria", "222", "99999-2222");
        Pessoa pessoa3 = new Recepcionista("Ana", "333", "99999-3333");
        Pessoa pessoa4 = new Gerente("Carlos", "444", "99999-4444");
    
        pessoa1.exibirDados();
        pessoa2.exibirDados();
        pessoa3.exibirDados();
        pessoa4.exibirDados();
    
        Quarto quarto = new Quarto(101, "Simples", 150.0);
        quarto.exibirQuarto();
        
        QuartoSimples simples = new QuartoSimples(101);
        QuartoDuplo duplo = new QuartoDuplo(102);
        Suite suite = new Suite(103);

        simples.exibirQuarto();
        duplo.exibirQuarto();
        suite.exibirQuarto();

        Hospede hospede = new Hospede("João", "111", "99999-1111");

        Reserva reserva = new Reserva (1, hospede, quarto, LocalDate.of(2026, 12, 10), LocalDate.of(2026,12,13));

        reserva.exibirReserva();
        reserva.exibirDetalhes();

        Pagamento pagamento = new Pagamento(1, reserva, "Pix");

        pagamento.registrarPagamento();

        System.out.println("Valor pago: R$ " + pagamento.getValor());
        System.out.println("Está pago? " + pagamento.isPago());
    
        quarto.reservar();
        System.out.println("Disponível? " + quarto.isDisponivel());

        quarto.liberar();
        System.out.println("Disponível? " + quarto.isDisponivel());
    
        Hotel hotel1 = Hotel.getInstancia();
        Hotel hotel2 = Hotel.getInstancia();

        System.out.println(hotel1 == hotel2);

        hotel1.adicionarHospede(hospede);
        hotel1.adicionarQuarto(quarto);

        hotel1.listarHospedes();
        hotel1.listarQuartos();

        Hospede encontrado = hotel1.buscarHospede("111");

        if(encontrado != null){
            System.out.println("Hóspede encontrado: ");
            encontrado.exibirDados();
        }else {
            System.out.println("Hóspede não encontrado.");
        }

        CalculadoraDesconto calculadora = new CalculadoraDesconto();
        
        double valorOriginal = 500.00;

        double valorComDez = calculadora.aplicarDesconto(valorOriginal, new DescontoDezPorCento());
        double valorComVinte = calculadora.aplicarDesconto(valorOriginal, new DescontoVintePorCento());

        System.out.println("Com 10% de desconto: R$ " + valorComDez);
        System.out.println("Com 20% de desconto: R$ " + valorComVinte);








    }
}
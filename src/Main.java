import java.time.LocalDate;
import java.util.Scanner;
import modelo.Hospede;
import modelo.Hotel;
import modelo.Pagamento;
import modelo.Quarto;
import modelo.QuartoDuplo;
import modelo.QuartoSimples;
import modelo.Reserva;
import modelo.Suite;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao = 0;

        Hotel hotel1 = Hotel.getInstancia();

        while (opcao != 9) {

            System.out.println("\n===== SISTEMA DE GERENCIAMENTO DE HOTEL =====");
            System.out.println("1 - Cadastrar hóspede");
            System.out.println("2 - Listar hóspedes");
            System.out.println("3 - Buscar hóspede");
            System.out.println("4 - Cadastrar quarto");
            System.out.println("5 - Listar quartos");
            System.out.println("6 - Realizar reserva");
            System.out.println("7 - Listar reservas");
            System.out.println("8 - Registrar pagamento");
            System.out.println("9 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nome do hóspede: ");
                String nome = scanner.nextLine();

                System.out.print("CPF: ");
                String cpf = scanner.nextLine();

                System.out.print("Telefone: ");
                String telefone = scanner.nextLine();

                Hospede novoHospede = new Hospede(nome, cpf, telefone);

                hotel1.adicionarHospede(novoHospede);

                System.out.println("Hóspede cadastrado com sucesso!");

            } else if (opcao == 2) {
                System.out.println("\n===== HÓSPEDES CADASTRADOS =====");
                hotel1.listarHospedes();

            } else if (opcao == 3) {
                System.out.print("Digite o CPF do hóspede: ");
                String cpfBusca = scanner.nextLine();

                Hospede encontrado = hotel1.buscarHospede(cpfBusca);

                if (encontrado != null) {
                    System.out.println("\nHóspede encontrado:");
                    encontrado.exibirDados();
                } else {
                    System.out.println("Hóspede não encontrado.");
                }
            } else if (opcao == 4) {
                System.out.println("===== CADASTRO DE QUARTO =====");
                System.out.println("1 - Simples");
                System.out.println("2 - Duplo");
                System.out.println("3 - Suíte");

                System.out.print("Escolha o tipo de quarto: ");
                int tipo = scanner.nextInt();

                System.out.print("Número do quarto: ");
                int numero = scanner.nextInt();

                if (tipo == 1) {
                    hotel1.adicionarQuarto(new QuartoSimples(numero));
                } else if (tipo == 2) {
                    hotel1.adicionarQuarto(new QuartoDuplo(numero));
                } else if (tipo == 3) {
                    hotel1.adicionarQuarto(new Suite(numero));
                } else {
                    System.out.println("Tipo inválido!");
                }

                if (tipo >= 1 && tipo <= 3) {
                    System.out.println("Quarto cadastrado com sucesso!");
                }
            } else if (opcao == 5) {
                System.out.println("\n===== QUARTOS CADASTRADOS =====");
                hotel1.listarQuartos();

            } else if (opcao == 6) {
                System.out.println("\n===== REALIZAR RESERVA =====");

                System.out.print("Digite o CPF do hóspede: ");
                String cpf = scanner.nextLine();

                Hospede hospede = hotel1.buscarHospede(cpf);

                if (hospede == null) {
                    System.out.println("Hóspede não encontrado!");
                } else {
                    System.out.print("Digite o número do quarto: ");
                    int numero = scanner.nextInt();
                    scanner.nextLine();

                    Quarto quarto = hotel1.buscarQuarto(numero);

                    if (quarto == null) {
                        System.out.println("Quarto não encontrado!");
                    } else if (!quarto.isDisponivel()) {
                        System.out.println("Quarto indisponível!");
                    } else {
                        System.out.print("Data de entrada (AAAA-MM-DD): ");
                        LocalDate entrada = LocalDate.parse(scanner.nextLine());

                        System.out.print("Data de saída (AAAA-MM-DD): ");
                        LocalDate saida = LocalDate.parse(scanner.nextLine());

                        if (!saida.isAfter(entrada)) {
                            System.out.println("A data de saída deve ser posterior à entrada!");
                        } else {
                            Reserva reserva = new Reserva(
                            hotel1.getProximoCodigoReserva(),hospede, quarto, entrada, saida);
                            
                            hotel1.adicionarReserva(reserva);
                            quarto.reservar();

                            System.out.println("Reserva realizada com sucesso!");
                            reserva.exibirReserva();
                        }
                    }
                }

            } else if (opcao == 7) {
                System.out.println("\n===== RESERVAS CADASTRADAS =====");
                hotel1.listarReservas();

            } else if (opcao == 8) {
                System.out.println("\n===== REGISTRAR PAGAMENTO =====");

                System.out.print("Digite o código da reserva: ");
                int codigo = scanner.nextInt();
                scanner.nextLine();

                Reserva reserva = hotel1.buscarReserva(codigo);

                if (reserva == null) {
                    System.out.println("Reserva não encontrada!");
                } else {
                    System.out.println("1 - Dinheiro");
                    System.out.println("2 - Pix");
                    System.out.println("3 - Cartão");

                    System.out.print("Escolha a forma de pagamento: ");
                    int forma = scanner.nextInt();
                    scanner.nextLine();

                    String formaPagamento = "";

                    if (forma == 1) {
                        formaPagamento = "Dinheiro";
                    } else if (forma == 2) {
                        formaPagamento = "Pix";
                    } else if (forma == 3) {
                        formaPagamento = "Cartão";
                    }

                    if (forma >= 1 && forma <= 3) {
                        Pagamento pagamento = new Pagamento(
                                codigo, reserva, formaPagamento);

                        pagamento.registrarPagamento(formaPagamento);
                        hotel1.adicionarPagamento(pagamento);
                    } else {
                        System.out.println("Forma de pagamento inválida!");
                    }
                }
            } else if (opcao == 9) {
                System.out.println("Encerrando o sistema...");

            } else {
                System.out.println("Opção inválida!");
            }

        }

        scanner.close();
    }
}

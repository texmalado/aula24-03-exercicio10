import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        // Nome: Rafael Caetano Braga
        // Matrícula: 1261937255

        Scanner scanner = new Scanner(System.in);

        double saldoIncial = 1000.00;
        double saldo = saldoIncial;
        int opc;

        System.out.printf("=== CAIXA ELETRÔNICO ===%n1 - Depositar%n2 - Sacar%n3 - Consultar saldo%n0 - Sair");
        System.out.println("Escolha: ");
        opc = scanner.nextInt();

        while (opc != 0) {
            switch (opc) {
                case 1:
                    System.out.println("Valor do depósito: ");
                    double dep = scanner.nextDouble();
                    if (dep <= 0)
                        System.out.println("Valor do depósito não pode ser negativo");
                    else {
                        saldo += dep;
                        System.out.printf("Depósito realizado. Novo saldo: R$ %.2f%n",saldo);
                    }
                    break;
                
                case 2:
                    System.out.println("Valor do saque: ");
                    double saque = scanner.nextDouble();
                    if (saque > saldo)
                        System.out.printf("Saldo insuficiente. Saldo disponível: R$ %.2f%n",saldo);
                    else {
                        saldo -= saque;
                        System.out.printf("Saque realizado. Novo saldo: R$ %.2f%n",saldo);
                    }
                    break;

                case 3:
                    System.out.printf("R$ %.2f%n",saldo);
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
            System.out.printf("=== CAIXA ELETRÔNICO ===%n1 - Depositar%n2 - Sacar%n3 - Consultar saldo%n0 - Sair");
            System.out.println("Escolha: ");
            opc = scanner.nextInt();
        }
        System.out.println("Encerrando. Até logo!");
    }
}

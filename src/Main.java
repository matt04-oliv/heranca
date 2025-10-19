import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<ContaBancaria> contas = new ArrayList<>();

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Incluir conta (limite: 5)");
            System.out.println("2. Sacar");
            System.out.println("3. Depositar");
            System.out.println("4. Atualizar saldo das poupanças");
            System.out.println("5. Mostrar todas as contas");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();

            if (opcao == 0) {
                System.out.println("Encerrando...");
                break;

            } else if (opcao == 1) {
                if (contas.size() >= 5) {
                    System.out.println("Limite máximo de contas atingido!");
                    continue;
                }

                System.out.print("Nome do cliente: ");
                scanner.nextLine(); // limpar buffer
                String nome = scanner.nextLine();

                System.out.print("Número da conta: ");
                int numero = scanner.nextInt();

                System.out.print("Saldo inicial: ");
                double saldo = scanner.nextDouble();

                System.out.println("Tipo de conta (1 - Poupança / 2 - Especial / 3 - Normal): ");
                int tipo = scanner.nextInt();

                if (tipo == 1) {
                    System.out.print("Dia de rendimento: ");
                    int dia = scanner.nextInt();
                    contas.add(new ContaPoupanca(nome, numero, saldo, dia));

                } else if (tipo == 2) {
                    System.out.print("Limite especial: ");
                    double limite = scanner.nextDouble();
                    contas.add(new ContaEspecial(nome, numero, saldo, limite));

                } else {
                    contas.add(new ContaBancaria(nome, numero, saldo));
                }

                System.out.println("Conta criada com sucesso!");

            } else if (opcao == 2) {
                System.out.print("Número da conta: ");
                int numero = scanner.nextInt();
                ContaBancaria conta = buscarConta(contas, numero);
                if (conta != null) {
                    System.out.print("Valor a sacar: ");
                    double valor = scanner.nextDouble();
                    conta.sacar(valor);
                } else {
                    System.out.println("Conta não encontrada!");
                }

            } else if (opcao == 3) {
                System.out.print("Número da conta: ");
                int numero = scanner.nextInt();
                ContaBancaria conta = buscarConta(contas, numero);
                if (conta != null) {
                    System.out.print("Valor a depositar: ");
                    double valor = scanner.nextDouble();
                    conta.depositar(valor);
                } else {
                    System.out.println("Conta não encontrada!");
                }

            } else if (opcao == 4) {
                System.out.print("Taxa de rendimento (%): ");
                double taxa = scanner.nextDouble();
                for (ContaBancaria c : contas) {
                    if (c instanceof ContaPoupanca) {
                        ((ContaPoupanca) c).calcularNovoSaldo(taxa);
                    }
                }

            } else if (opcao == 5) {
                for (ContaBancaria c : contas) {
                    System.out.println("----------------------");
                    c.mostrarDados();
                }
            } else {
                System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }

    public static ContaBancaria buscarConta(ArrayList<ContaBancaria> contas, int numero) {
        for (ContaBancaria c : contas) {
            if (c.getNumConta() == numero) {
                return c;
            }
        }
        return null;
    }
}

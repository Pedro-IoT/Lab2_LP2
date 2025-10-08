package Lab2;

import java.util.Scanner;
import java.util.ArrayList;

public class Main{

    public static Conta encontrarContaPorNumero(ArrayList<Conta> listaDeContas, int numero) {
        for (Conta conta : listaDeContas) {
            if (conta.getNumero() == numero) {
             return conta; // retorna o objeto da conta
            }
        }
        return null; // retorna null se não encontrar nada
    }
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<Conta> contas = new ArrayList<>();
        int numContas = 100;    // recebe 100 para que a conta 1 seja de numero 101
        int saldoInicial = 0;   
        int entrada = 0;        // variável para entrada de dados

        do {
            System.out.println("=========== MENU DO SISTEMA ===========");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Realizar depósito");
            System.out.println("3 - Realizar saque");
            System.out.println("4 - Realizar transferência");
            System.out.println("5 - Listar contas");
            System.out.println("6 - Calcular total de tributos");
            System.out.println("7 - Sair");
            System.out.println("=========== Digite sua escolha ===========");

            entrada = leitor.nextInt();
            leitor.nextLine();  // Limpa o leitor

            double valor = 0;   // variável para entrada de dados
            switch (entrada){
                case 1:
                    System.out.println("========= CRIANDO CONTA =========");

                    System.out.print("Nome do cliente: ");
                    String cliente = leitor.nextLine();

                    System.out.println("\n\nQual conta deseja ciar:");
                    System.out.println("1 - Conta corrente");
                    System.out.println("2 - Conta poupança");
                    entrada = leitor.nextInt();
                    leitor.nextLine();
                    if(entrada == 1){
                        numContas++;
                        ContaCorrente conta = new ContaCorrente(numContas, cliente, saldoInicial);
                        contas.add(conta);
                        System.out.println("Conta corrente criada");
                        System.out.println("Número da conta " + conta.getNumero());
                    }
                    else if(entrada == 2){
                        numContas++;
                        ContaPoupanca conta = new ContaPoupanca(numContas, cliente, saldoInicial);
                        contas.add(conta);
                        System.out.println("Conta poupança criada");
                        System.out.println("Número da conta " + conta.getNumero());
                    }
                    else{
                        System.out.println("Valor inválido");
                    }
                    break;
                
                case 2:
                    System.out.println("========= Depósito =========");
                    System.out.print("Digite o número da conta para depósito: ");
                    entrada = leitor.nextInt();
                    leitor.nextLine();

                    Conta contaParaDeposito = encontrarContaPorNumero(contas, entrada);

                    if (contaParaDeposito != null) {    // checagem para saber se a conta existe de fato
                        System.out.print("Digite o valor a ser depositado: ");
                        valor = leitor.nextDouble();
                        leitor.nextLine();
                        contaParaDeposito.depositar(valor);
                        System.out.println("Depósito realizado com sucesso!");
                    } 
                    else{
                        System.out.println("Número da conta não encontrado");
                    }
                    break;

            case 3:
                    System.out.println("========= Saque =========");
                    System.out.print("Digite o número da conta que quer sacar: ");
                    entrada = leitor.nextInt();
                    leitor.nextLine();

                    Conta contaParaSaque = encontrarContaPorNumero(contas, entrada);

                    if(contaParaSaque != null){    // checagem para saber se a conta existe de fato
                        System.out.print("Digite o valor a ser sacado: ");
                        valor = leitor.nextDouble();
                        leitor.nextLine();
                        contaParaSaque.sacar(valor);
                    } 
                    else{
                        System.out.println("Número da conta não encontrado");
                    }
                    break;

            case 4:
                    System.out.println("========= Transferência =========");
                    System.out.print("Digite o número da conta origem: ");
                    int numContaOrigem = leitor.nextInt();
                    leitor.nextLine();

                    System.out.print("Digite o número da conta destino: ");
                    int numContaDestino = leitor.nextInt();
                    leitor.nextLine();

                    Conta contaOrigem = encontrarContaPorNumero(contas, numContaOrigem);
                    Conta contaDestino = encontrarContaPorNumero(contas, numContaDestino);

                    if(contaOrigem == null){    // checagem para saber se a conta existe de fato
                        System.out.println("Conta de origem não encontrada");
                    } 
                    else if(contaDestino == null){    // checagem para saber se a conta existe de fato
                        System.out.println("Conta de destino não encontrada");
                    } 
                    else{
                        System.out.print("Digite o valor a ser transferido: ");
                        valor = leitor.nextDouble();
                        leitor.nextLine();
                        contaOrigem.transferir(contaDestino, valor);
                    }
                    break;

                case 5:
                    System.out.println("========= Listar contas =========");
                    for(Conta account : contas){
                        System.out.println("Número: " + account.getNumero());
                        System.out.println("Cliente: " + account.getCliente());
                        System.out.println("Saldo: R$" + account.getSaldo());
                        if(account instanceof ContaCorrente){
                            System.out.println("Tipo de conta: Conta Corrente");
                        }
                        else{
                            System.out.println("Tipo de conta: Conta Poupança");
                        }
                    }

                    break;

                case 6:
                    System.out.println("========= Total de tributos =========");
                    double totalTributos = 0.0;
                    for (Conta account : contas) {
                        if (account instanceof ITributavel) {
                            ITributavel contaTributavel = (ITributavel) account;
                            totalTributos += contaTributavel.calculaTributos();
                        }
                    }
                    System.out.println("Total de tributos a recolher: R$ " + totalTributos);

                    break;


                case 7:
                    System.out.println("========= Encerrando =========");
                    break;

                default:
                    System.out.println("Escolha inválida!");
                    break;
            }
            
        } while (entrada != 7);
        leitor.close();

    }
}
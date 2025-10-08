package Lab2;

public class ContaCorrente extends Conta implements ITributavel{

    public ContaCorrente(int numero, String cliente, double saldo){
        super(numero, cliente, saldo);
    }

    @Override
    public void depositar(double valor){
        if(valor > 0){
            this.setSaldo(this.getSaldo() + valor);
            System.out.println("R$ " + valor + " depositado com sucesso");
        }
        else{
            System.out.println("Valor inválido, depósito não realizado");
        }
    }


    @Override
    public void sacar(double valor){

        if(valor > 0 && this.getSaldo() - 1.05 * valor >= 0){   // checar se há saldo suficiente
            this.setSaldo(this.getSaldo() - valor * 1.05);  // desconta a taxa e o saque do saldo

            System.out.println("Saque realizado com sucesso");
            System.out.println("Novo saldo da conta: R$ " + this.getSaldo());
        }
        else if(valor < 0){
            System.out.println("Valor de saque inválido");
        }
        else if(this.getSaldo() - 1.05 * valor < 0){
            System.out.println("Saldo insuficiente para esse saque");
        }
    }

    @Override
    public void transferir(Conta destino, double valor){
        
        if(valor > 0 && this.getSaldo() - 1.05 * valor >= 0){
            this.setSaldo(this.getSaldo() - valor * 1.05);
            destino.setSaldo(valor + destino.getSaldo());

            System.out.println("Transferência realizado com sucesso!");
            System.out.println("Saldo após operação: R$ " + this.getSaldo());
        }
        else if(valor < 0){
            System.out.println("Valor de transferência inválido");
        }
        else if(this.getSaldo() - 1.05 * valor < 0){
            System.out.println("Saldo insuficiente para essa operação");
        }
    }

    @Override
    public double calculaTributos(){
        return this.getSaldo() * 0.01;
    }
}
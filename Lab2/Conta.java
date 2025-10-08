package Lab2;

public abstract class Conta{

    private int numero;
    private String cliente;
    private double saldo;

    public Conta(int numero, String cliente, double saldo){
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldo;
    }

    public int getNumero(){
        return this.numero;
    }
    public String getCliente(){
        return this.cliente;
    }
    public double getSaldo(){
        return this.saldo;
    }

    public void setSaldo(double valor){
        this.saldo = valor;
    }

    public abstract void depositar(double valor);
    public abstract void sacar(double valor);
    public abstract void transferir(Conta destino, double valor);
}
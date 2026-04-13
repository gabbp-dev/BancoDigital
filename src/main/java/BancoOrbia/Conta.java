package BancoOrbia;

public abstract class Conta implements iConta {
    protected int agencia;
    protected int conta;
    protected double saldo;
    private static final int AGENCIA_PADRAO = 1 ;
    private static  int SEQUENCIAL = 1 ;

    public Conta() {
        this.agencia = AGENCIA_PADRAO;
        this.conta = SEQUENCIAL++;
    }
    public void sacar( double valor){
        saldo -= valor;
    }
    public void depositar(double valor){
        saldo += valor;
    }
     public void transferir(double valor, Conta contaDestino){
       sacar(valor);
        contaDestino.depositar(valor);
     }
     protected void imprimirInfosComuns(){
         System.out.println(String.format("Agencia: %d", this.agencia));
         System.out.println(String.format("Conta: %d", this.conta));
         System.out.println(String.format("Saldo: %.2f", this.saldo));
     }






    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public int getConta() {
        return conta;
    }

    public void setConta(int conta) {
        this.conta = conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}


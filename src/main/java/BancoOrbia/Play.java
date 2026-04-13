package BancoOrbia;

public class Play {
    public static void main(String[] args) {
        Conta cc = new ContaCorrente();

        cc.depositar(100);

        Conta pp = new ContaPoupança();

        cc.transferir(50, pp);

        cc.imprimirExtrato();
        pp.imprimirExtrato();
    }
}

public class ContaPoupanca extends ContaBancaria {
    private int diaRendimento;

    public ContaPoupanca(String nomeCliente, int numConta, double saldo, int diaRendimento) {
        super(nomeCliente, numConta, saldo);
        this.diaRendimento = diaRendimento;
    }

    public void calcularNovoSaldo(double taxaRendimento) {
        double novoSaldo = saldo + (saldo * taxaRendimento / 100);
        saldo = novoSaldo;
        System.out.println("Novo saldo com rendimento: " + saldo);
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Dia de rendimento: " + diaRendimento);
    }
}

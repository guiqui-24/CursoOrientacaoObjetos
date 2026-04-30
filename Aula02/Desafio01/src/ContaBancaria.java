public class ContaBancaria {
    private int numeroConta;
    private double saldo;
    public String titular;

    public void setTitular(String titular) {
        this.titular = titular;
    }
    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }
    public void getSaldo(double saldo) {
        this.saldo = saldo;
    }
}

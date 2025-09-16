public class contaBancaria {
    public int numeroDaConta;
    public double saldo;

    public contaBancaria(int numeroDaConta, double saldo){
        this.numeroDaConta = numeroDaConta;
        this.saldo = saldo;
    }

    @Override
    public String toString(){
        return String.format("\n Número da conta: %s \n Saldo: %s", numeroDaConta, saldo);
    }
}
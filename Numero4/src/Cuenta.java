public abstract class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial >= 0 ? saldoInicial : 0;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito de $" + monto + ". Saldo: $" + this.saldo);
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && this.saldo >= monto) {
            this.saldo -= monto;
            System.out.println("Retiro de $" + monto + ". Saldo: $" + this.saldo);
        } else {
            System.out.println("Fondos insuficientes o monto inválido.");
        }
    }
}

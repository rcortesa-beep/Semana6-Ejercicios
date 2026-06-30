public class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
            System.out.println("Saldo inicial invalido. Se inicializo en 0.0");
        }
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Deposito exitoso de $" + monto + ". Nuevo saldo: $" + this.saldo);
        } else {
            System.out.println("El monto a depositar debe ser mayor a 0.");
        }
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor a 0.");
            return;
        }

        if (this.saldo >= monto) {
            this.saldo -= monto;
            System.out.println("Retiro exitoso de $" + monto + ". Nuevo saldo: $" + this.saldo);
        } else {
            System.out.println("Fondos insuficientes para retirar $" + monto + ". Saldo actual: $" + this.saldo);
        }
    }
}

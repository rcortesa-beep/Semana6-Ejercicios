public class CuentaAhorros extends Cuenta {
    public CuentaAhorros(double saldoInicial) {
        super(saldoInicial >= 100 ? saldoInicial : 100);
        if (saldoInicial < 100) {
            System.out.println("Aviso: CuentaAhorros requiere un saldo minimo inicial de $100. Ajustado automaticamente.");
        }
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor a 0.");
            return;
        }

        if (this.getSaldo() - monto < 100) {
            System.out.println("Retiro denegado: Una Cuenta de Ahorros debe mantener siempre un saldo minimo de $100.");
            System.out.println("Saldo actual: $" + this.getSaldo() + " | Intento de retiro: $" + monto);
        } else {
            super.retirar(monto);
        }
    }
}

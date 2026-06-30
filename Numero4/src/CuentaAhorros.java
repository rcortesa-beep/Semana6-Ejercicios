public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(double saldoInicial) {
        super(saldoInicial >= 100 ? saldoInicial : 100);
    }

    public void retirar(double monto) {
        if (this.getSaldo() - monto < 100) {
            System.out.println("Retiro denegado: El saldo no puede ser menor a $100.");
        } else {
            super.retirar(monto); // Reutiliza el retiro seguro de la clase abstracta
        }
    }
}

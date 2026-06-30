public class Main {
    public static void main(String[] args) {
        System.out.println("Cuenta Abstracta");

        CuentaAhorros ahorro = new CuentaAhorros(150);
        System.out.println("Saldo inicial: $" + ahorro.getSaldo());

        System.out.println("\nIntento de retiro de $80");
        ahorro.retirar(80);

        System.out.println("\nDepositando $100");
        ahorro.depositar(100);

        System.out.println("\nIntento de retiro de $80");
        ahorro.retirar(80);
    }
}
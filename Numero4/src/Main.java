public class Main {
    public static void main(String[] args) {
        System.out.println("Cuenta General. Saldo de inicio $150");
        Cuenta cuentaNormal = new Cuenta(150);
        cuentaNormal.retirar(80);
        cuentaNormal.retirar(100);

        System.out.println("\nCuenta de Ahorros. Saldo de inicio $200");
        CuentaAhorros cuentaAhorros = new CuentaAhorros(200);

        System.out.println("\nCaso 1: Retirar $50");
        cuentaAhorros.retirar(50);

        System.out.println("\nCaso 2: Retirar $60");
        cuentaAhorros.retirar(60);

        System.out.println("\nCaso 3: Depositar $100 y luego retirar $60");
        cuentaAhorros.depositar(100);
        cuentaAhorros.retirar(60);

    }
}
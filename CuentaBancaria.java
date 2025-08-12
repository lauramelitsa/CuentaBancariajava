public class CuentaBancaria {
    String titular;
    int numeroCuenta;
    int saldo;

    public CuentaBancaria(String titular, int numeroCuenta, int saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void depositar(int cantidad) {
        saldo += cantidad;
        System.out.println(titular + " depositó $" + cantidad);
    }

    public void retirar(int cantidad) {
        saldo -= cantidad;
        System.out.println(titular + " retiró $" + cantidad);
    }

    public void transferir(CuentaBancaria destino, int cantidad) {
        saldo -= cantidad;
        destino.saldo += cantidad;
        System.out.println(titular + " transfirió $" + cantidad + " a " + destino.titular);
    }

    public void mostrarInformacion() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Michael", 183, 200000);
        CuentaBancaria cuenta2 = new CuentaBancaria("Laura", 456, 50000);

        cuenta1.mostrarInformacion();
        cuenta2.mostrarInformacion();

        System.out.println("\nAcciones bancarias");
        cuenta1.depositar(50000);
        cuenta1.retirar(30000);
        cuenta1.transferir(cuenta2, 20000);

        System.out.println("\nInformación Cuentas");
        cuenta1.mostrarInformacion();
        cuenta2.mostrarInformacion();
    }
}

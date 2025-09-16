public class CuentaBancaria {
    private double saldo;

    public CuentaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso: $" + monto);
        } else {
            System.out.println("Error: El monto a depositar debe ser positivo.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0) {
            if (monto <= saldo) {
                saldo -= monto;
                System.out.println("Retiro exitoso: $" + monto);
            } else {
                System.out.println("Error: Fondos insuficientes. Saldo actual: $" + saldo);
            }
        } else {
            System.out.println("Error: El monto a retirar debe ser positivo.");
        }
    }

    public double consultarSaldo() {
        return saldo;
    }
}
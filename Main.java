java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Gestión de Cuentas Bancarias");
        System.out.println("****************************");
        System.out.println();

        List<CuentaBancaria> cuentas = new ArrayList<>();
        cuentas.add(new CuentaBancaria(1000.0));
        cuentas.add(new CuentaBancaria(500.0));

        // Operaciones sobre las cuentas
        cuentas.get(0).depositar(200.0);
        cuentas.get(0).retirar(300.0);
        cuentas.get(1).retirar(600.0); // Intentar retirar más del saldo

        System.out.println();
        System.out.println("Saldos finales:");
        System.out.println("---");

        for (int i = 0; i < cuentas.size(); i++) {
            CuentaBancaria cuenta = cuentas.get(i);
            System.out.println("Cuenta " + (i + 1) + ": $" + cuenta.consultarSaldo());
        }
    }
}
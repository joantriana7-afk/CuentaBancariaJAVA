package banco;

public class Main {
    public static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaAhorros(
                "001", "Carlos Pérez", 800000, 2.5, 200000
        );

        CuentaBancaria cuenta2 = new CuentaCorriente(
                "002", "Empresa Andina S.A.", 300000, 15000, 100000
        );

        CuentaBancaria cuenta3 = new CuentaInversion(
                "003", "Ana Gómez", 1000000, 12.0, 12, 25000
        );

        System.out.println(cuenta1.describir());
        System.out.println("Comisión: $" + cuenta1.calcularComision());
        cuenta1.realizarRetiro(500000.0);
        System.out.println("Saldo final: $" + cuenta1.getSaldo());

        System.out.println("----------");

        System.out.println(cuenta2.describir());
        System.out.println("Comisión: $" + cuenta2.calcularComision());
        cuenta2.realizarRetiro(500000.0);
        System.out.println("Saldo final: $" + cuenta2.getSaldo());

        System.out.println("----------");

        System.out.println(cuenta3.describir());
        System.out.println("Comisión: $" + cuenta3.calcularComision());
        cuenta3.realizarRetiro(500000.0);
        System.out.println("Saldo final: $" + cuenta3.getSaldo());

        /*
         ¿Por qué fue necesario usar CuentaBancaria como tipo de variable?
         Porque así puedo guardar distintos tipos de cuentas en variables del mismo tipo padre
         y usar polimorfismo sin depender del tipo específico en Main.
         La ventaja es que Main queda más general, más limpio y más fácil de ampliar
         si después agregan otra clase hija como CuentaNomina.
        */
    }
}
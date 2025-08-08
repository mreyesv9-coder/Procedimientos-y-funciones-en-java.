import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static double saldo = 1000.0; // Saldo inicial de ejemplo
    private static Scanner scanner = new Scanner(System.in);
    private static List<String> historialTransacciones = new ArrayList<>();

    /**
     * Procedimiento para mostrar el menú de opciones.
     */
    public static void mostrarMenu() {
        System.out.println("\n--- Menú Principal ---");
        System.out.println("1. Consultar saldo");
        System.out.println("2. Depositar dinero");
        System.out.println("3. Retirar dinero");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Procedimiento para consultar y mostrar el saldo actual.
     * para saldoActual El saldo actual del usuario.
     */
    public static void consultarSaldo(double saldoActual) {
        String mensaje = "Su saldo actual es: Q" + String.format("%.2f", saldoActual);
        System.out.println("\n--- Consulta de Saldo ---");
        System.out.println(mensaje);
        historialTransacciones.add("Consulta de saldo: " + mensaje);
    }

    /**
     * Procedimiento para depositar dinero en la cuenta.
     * para saldoActual El saldo actual del usuario.
     * return El nuevo saldo después del depósito.
     */
    public static double depositarDinero(double saldoActual) {
        System.out.println("\n--- Depósito de Dinero ---");
        System.out.print("Ingrese el monto a depositar: ");
        double monto = scanner.nextDouble();
        String mensaje;

        if (monto > 0) {
            saldoActual += monto;
            mensaje = "Depósito exitoso. Nuevo saldo: Q" + String.format("%.2f", saldoActual);
            System.out.println(mensaje);
        } else {
            mensaje = "Error: El monto a depositar debe ser mayor que cero.";
            System.out.println(mensaje);
        }
        historialTransacciones.add("Depósito: Q" + String.format("%.2f", monto) + " - " + mensaje);
        return saldoActual;
    }

    /**
     * Procedimiento para retirar dinero de la cuenta.
     * para saldoActual El saldo actual del usuario.
     * return El nuevo saldo después del retiro.
     */
    public static double retirarDinero(double saldoActual) {
        System.out.println("\n--- Retiro de Dinero ---");
        System.out.print("Ingrese el monto a retirar: Q");
        double monto = scanner.nextDouble();
        String mensaje;

        if (monto > 0) {
            if (saldoActual >= monto) {
                saldoActual -= monto;
                mensaje = "Retiro exitoso. Nuevo saldo: Q" + String.format("%.2f", saldoActual);
                System.out.println(mensaje);
            } else {
                mensaje = "Error: Saldo insuficiente.";
                System.out.println(mensaje);
            }
        } else {
            mensaje = "Error: El monto a retirar debe ser mayor que cero.";
            System.out.println(mensaje);
        }
        historialTransacciones.add("Retiro: Q" + String.format("%.2f", monto) + " - " + mensaje);
        return saldoActual;
    }

    /**
     * Procedimiento para imprimir el historial de transacciones.
     */
    public static void imprimirHistorial() {
        System.out.println("\n--- Historial de Transacciones ---");
        if (historialTransacciones.isEmpty()) {
            System.out.println("No hay transacciones registradas.");
        } else {
            for (String transaccion : historialTransacciones) {
                System.out.println(transaccion);
            }
        }
    }

    /**
     * Procedimiento principal que controla el flujo del programa.
     */
    public static void iniciarSesion() {
        System.out.println("Bienvenido al Cajero Automático");
        boolean salir = false;

        do {
            mostrarMenu();
            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    consultarSaldo(saldo);
                    break;
                case 2:
                    saldo = depositarDinero(saldo);
                    break;
                case 3:
                    saldo = retirarDinero(saldo);
                    break;
                case 4:
                    salir = true;
                case 5:
                    System.out.println("\nGracias por usar el Cajero Automático. ¡Hasta luego!");
                    imprimirHistorial(); // Llama al nuevo procedimiento al salir
                    break;
                default:
                    System.out.println("\nOpción no válida. Por favor, intente de nuevo.");
            }
        } while (!salir);
    }
    public static void main(String[] args) {
        iniciarSesion();
        scanner.close();
}
}
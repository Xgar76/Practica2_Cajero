package View;
import java.util.Scanner;
import Controller.*;
import Model.*;

public class cajeroView {
    private Scanner scanner;
    private cajeroController controlador;

    public cajeroView() {
        scanner = new Scanner(System.in);
        controlador = new cajeroController();
    }

    public void iniciar() {

        System.out.println("=== Cajero ===");

        Usuario usuarioActual = null;
        int intentos = 0;

        while (intentos < 3 && usuarioActual == null) {
            System.out.print("PIN: ");
            String pin = scanner.nextLine();
            usuarioActual = controlador.iniciarSesion(pin);

            if (usuarioActual == null) {
                System.out.println("PIN incorrecto");
                intentos++;
            }
        }

        if (usuarioActual == null) {
            System.out.println("Demasiados intentos");
            return;
        }

        boolean salir = false;

        while (!salir) {

            System.out.println("1. Ver saldo");
            System.out.println("2. Retirar");
            System.out.println("3. Depositar");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");

            int opcion = scanner.nextInt();

            if (opcion == 1) {
                System.out.println("Saldo: " + usuarioActual.obtenerSaldo());
            }

            if (opcion == 2) {
                System.out.print("Cantidad: ");
                double cantidad = scanner.nextDouble();
                if (usuarioActual.retirar(cantidad)) {
                    System.out.println("Retiro exitoso");
                } else {
                    System.out.println("Fondos insuficientes");
                }
            }

            if (opcion == 3) {
                System.out.print("Cantidad: ");
                double cantidad = scanner.nextDouble();
                usuarioActual.depositar(cantidad);
                System.out.println("Deposito exitoso");
            }

            if (opcion == 4) {
                salir = true;
            }
        }
    }
}

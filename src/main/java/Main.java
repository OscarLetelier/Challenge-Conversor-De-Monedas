
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CurrencyService service = new CurrencyService();

        System.out.println("  Bienvenido al Conversor de Monedas  ");

        while (true) {
            try {
                System.out.println("\nSeleccione una opción:");
                System.out.println("1. Convertir moneda");
                System.out.println("2. Salir");
                System.out.print("Opción: ");

                int option = Integer.parseInt(scanner.nextLine());

                if (option == 2) {
                    System.out.println("Gracias por usar el conversor. ¡Adiós!");
                    break;
                }

                if (option == 1) {
                    System.out.print("Ingrese el código de la moneda base (ej. USD): ");
                    String base = scanner.nextLine().toUpperCase();

                    System.out.print("Ingrese el código de la moneda destino (ej. CLP): ");
                    String target = scanner.nextLine().toUpperCase();

                    System.out.print("Ingrese la cantidad a convertir: ");
                    double amount = Double.parseDouble(scanner.nextLine());

                    // Llamada a la API
                    CurrencyResponse response = service.convertCurrency(base, target, amount);

                    System.out.printf("Tasa de conversión: %.2f%n", response.conversion_rate());
                    System.out.printf("Resultado: %.2f %s = %.2f %s%n",
                            amount, base, response.conversion_result(), target);
                } else {
                    System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingrese un número válido.");
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
package lad.com.alura.conversormoneda;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal con el menú interactivo del conversor
 */
public class ConversorApp {

    private static ServicioAPI servicioAPI = new ServicioAPI();
    private static Scanner scanner = new Scanner(System.in);
    private static List<RegistroConversion> historial = new ArrayList<>();

    public static void main(String[] args) {
        int opcion = 0;

        System.out.println("********************************************************");
        System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
        System.out.println("********************************************************");

        while (opcion != 13) {
            mostrarMenu();
            opcion = leerOpcion();

            if (opcion >= 1 && opcion <= 10) {
                procesarConversion(opcion);
            } else if (opcion == 11) {
                mostrarHistorial();
            } else if (opcion == 12) {
                limpiarHistorial();
            } else if (opcion == 13) {
                System.out.println("\n¡Gracias por usar el Conversor de Monedas!");
                System.out.println("Conversiones realizadas en esta sesión: " + historial.size());
                System.out.println("¡Hasta pronto!");
            } else {
                System.out.println("\n Opción no válida. Por favor elija del 1 al 13.");
            }
        }

        scanner.close();
    }

    /**
     * Muestra el menú de opciones
     */
    private static void mostrarMenu() {
        System.out.println("\n1) Dólar >>> Peso argentino");
        System.out.println("2) Peso argentino >>> Dólar");
        System.out.println("3) Dólar >>> Real brasileño");
        System.out.println("4) Real brasileño >>> Dólar");
        System.out.println("5) Dólar >>> Peso colombiano");
        System.out.println("6) Peso colombiano >>> Dólar");
        System.out.println("7) Dólar >>> Boliviano boliviano");
        System.out.println("8) Boliviano boliviano >>> Dólar");
        System.out.println("9) Dólar >>> Peso chileno");
        System.out.println("10) Peso chileno >>> Dólar");
        System.out.println("11) Ver historial de conversiones");
        System.out.println("12) Limpiar historial");
        System.out.println("13) Salir");
        System.out.println("Elija una opción válida: ");
        System.out.print("********************************************************\n");
    }

    /**
     * Lee la opción del usuario
     */
    private static int leerOpcion() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine(); // Limpiar el buffer
            return -1; // Retorna una opción inválida
        }
    }

    /**
     * Procesa la conversión según la opción elegida
     */
    private static void procesarConversion(int opcion) {
        String monedaOrigen = "";
        String monedaDestino = "";
        String nombreOrigen = "";
        String nombreDestino = "";

        // Determinar las monedas según la opción
        switch (opcion) {
            case 1:
                monedaOrigen = "USD";
                monedaDestino = "ARS";
                nombreOrigen = "Dólar estadounidense";
                nombreDestino = "Peso argentino";
                break;
            case 2:
                monedaOrigen = "ARS";
                monedaDestino = "USD";
                nombreOrigen = "Peso argentino";
                nombreDestino = "Dólar estadounidense";
                break;
            case 3:
                monedaOrigen = "USD";
                monedaDestino = "BRL";
                nombreOrigen = "Dólar estadounidense";
                nombreDestino = "Real brasileño";
                break;
            case 4:
                monedaOrigen = "BRL";
                monedaDestino = "USD";
                nombreOrigen = "Real brasileño";
                nombreDestino = "Dólar estadounidense";
                break;
            case 5:
                monedaOrigen = "USD";
                monedaDestino = "COP";
                nombreOrigen = "Dólar estadounidense";
                nombreDestino = "Peso colombiano";
                break;
            case 6:
                monedaOrigen = "COP";
                monedaDestino = "USD";
                nombreOrigen = "Peso colombiano";
                nombreDestino = "Dólar estadounidense";
                break;
            case 7:
                monedaOrigen = "USD";
                monedaDestino = "BOB";
                nombreOrigen = "Dólar estadounidense";
                nombreDestino = "Boliviano boliviano";
                break;
            case 8:
                monedaOrigen = "BOB";
                monedaDestino = "USD";
                nombreOrigen = "Boliviano boliviano";
                nombreDestino = "Dólar estadounidense";
                break;
            case 9:
                monedaOrigen = "USD";
                monedaDestino = "CLP";
                nombreOrigen = "Dólar estadounidense";
                nombreDestino = "Peso chileno";
                break;
            case 10:
                monedaOrigen = "CLP";
                monedaDestino = "USD";
                nombreOrigen = "Peso chileno";
                nombreDestino = "Dólar estadounidense";
                break;
        }

        // Solicitar el monto con validaciòn
        System.out.print("\nIngrese el monto a convertir: ");
        double monto = 0;
        try {
            monto = scanner.nextDouble();

            if (monto <= 0) {
                System.out.println(" El monto debe ser mayor a 0.");
                return;
            }

        } catch (Exception e) {
            System.out.println(" Monto inválido.");
            scanner.nextLine();
            return;
        }

        // Crear la moneda de origen
        Moneda origen = new Moneda(monedaOrigen, nombreOrigen, monto);

        try {
            // Realizar la conversión usando la API
            ConversionMoneda conversion = servicioAPI.realizarConversion(origen, monedaDestino);
            conversion.getMonedaDestino().setNombre(nombreDestino);

            // Obtener el monto convertido y la tasa
            double montoConvertido = conversion.getMonedaDestino().getMonto();
            double tasa = conversion.getTasaConversion();

            // Mostrar resultado con formato personalizado
            System.out.println("\n Conversión exitosa:");
            System.out.printf("El valor %.2f [%s] corresponde al valor final de =>>> %.2f [%s]\n",
                    monto, monedaOrigen, montoConvertido, monedaDestino);
            System.out.printf("Tasa de conversión aplicada: %.4f\n", tasa);
            System.out.println("********************************************************");

            // Guardar en el historial con marca de tiempo
            RegistroConversion registro = new RegistroConversion(conversion);
            historial.add(registro);

            System.out.println(" Conversión guardada en el historial.");

        } catch (IOException | InterruptedException e) {
            System.out.println("\n Error al conectar con la API: " + e.getMessage());
            System.out.println("Por favor, verifica tu conexión a internet.");
        }
    }

    /**
     * Muestra el historial de conversiones con marcas de tiempo
     */
    private static void mostrarHistorial() {
        System.out.println("\n ========== HISTORIAL DE CONVERSIONES ==========");

        if (historial.isEmpty()) {
            System.out.println("No hay conversiones registradas aún.");
            System.out.println("Realiza tu primera conversión para verla aquí.");
        } else {
            System.out.println("Total de conversiones realizadas: " + historial.size());
            System.out.println();

            int contador = 1;
            for (RegistroConversion registro : historial) {
                System.out.println(contador + "." + registro);
                contador++;
            }
        }

        System.out.println("===================================================");
    }

    /**
     * Limpia el historial de conversiones
     */
    private static void limpiarHistorial() {
        if (historial.isEmpty()) { // Si el historial está vacío
            System.out.println("\n El historial ya está vacío.");
        } else {
            System.out.print("\n¿Está seguro de que desea limpiar el historial? (S/N): ");
            scanner.nextLine(); // Limpiar buffer
            String confirmacion = scanner.nextLine().trim().toUpperCase();

            if (confirmacion.equals("S") || confirmacion.equals("SI")) {
                int cantidad = historial.size();
                historial.clear();
                System.out.println(" Historial limpiado. " + cantidad + " registro(s) eliminado(s).");
            } else {
                System.out.println(" Operación cancelada. Historial conservado.");
            }
        }
    }
}

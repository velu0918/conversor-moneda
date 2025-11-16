package lad.com.alura.conversormoneda;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ServicioAPI {

    private static final String API_KEY = cargarApiKey();
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    private final HttpClient client;

    /**
     * Lee la API_KEY desde el archivo .env en la raíz del proyecto
     */
    private static String cargarApiKey() {
        // Intenta leer del archivo .env
        try (BufferedReader br = new BufferedReader(new FileReader(".env"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                // Ignorar líneas vacías y comentarios
                if (linea.isEmpty() || linea.startsWith("#")) {
                    continue;
                }
                // Buscar API_KEY=valor
                if (linea.startsWith("API_KEY=")) {
                    String key = linea.substring("API_KEY=".length()).trim();
                    if (!key.isEmpty()) {
                        return key;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println(" Error al leer el archivo .env: " + e.getMessage());
        }

        // Si no lo encuentra en .env, intenta variable de entorno del sistema
        String envKey = System.getenv("API_KEY");
        if (envKey != null && !envKey.isBlank()) {
            return envKey;
        }

        // Si no lo encuentra, lanzar error descriptivo
        throw new IllegalStateException("""
             ERROR: No se encontró la variable API_KEY.
            
            Soluciones:
            1. Crea un archivo .env en la raíz del proyecto con:
               API_KEY=tu_clave_aqui
            
            2. O configúrala en Edit Configurations de IntelliJ.
        """);
    }

    public ServicioAPI() {
        // Validación profesional: evita errores silenciosos
        if (API_KEY == null || API_KEY.isBlank()) {
            throw new IllegalStateException("""
                ❌ ERROR: La API_KEY está vacía.
                Verifica tu archivo .env o las variables de entorno.
            """);
        }
        this.client = HttpClient.newHttpClient();
    }

    /**
     * Obtiene la tasa de conversión entre dos códigos de moneda.
     */
    public double obtenerTasa(String monedaOrigen, String monedaDestino)
            throws IOException, InterruptedException {

        String url = BASE_URL + API_KEY + "/pair/" + monedaOrigen + "/" + monedaDestino;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());

        return extraerTasaDelJson(response.body());
    }

    /**
     * Extrae la tasa de conversión del JSON devuelto por la API.
     */
    private double extraerTasaDelJson(String jsonRespuesta) {

        JsonObject root = JsonParser.parseString(jsonRespuesta).getAsJsonObject();

        if (!root.has("conversion_rate")) {
            throw new IllegalStateException("La API respondió algo inesperado: " + root);
        }

        return root.get("conversion_rate").getAsDouble();
    }

    /**
     * Realiza la conversión completa.
     */
    public ConversionMoneda realizarConversion(Moneda origen, String codigoDestino)
            throws IOException, InterruptedException {

        double tasa = obtenerTasa(origen.getCodigo(), codigoDestino);

        Moneda destino = new Moneda(codigoDestino, "", 0);
        ConversionMoneda conversion = new ConversionMoneda(origen, destino, tasa);

        conversion.convertir();
        return conversion;
    }
}
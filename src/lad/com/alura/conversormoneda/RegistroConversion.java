package lad.com.alura.conversormoneda;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase que representa un registro de conversión con marca de tiempo
 */
public class RegistroConversion {
    private ConversionMoneda conversion;
    private LocalDateTime fechaHora;

    // Constructor
    public RegistroConversion(ConversionMoneda conversion) {
        this.conversion = conversion;
        this.fechaHora = LocalDateTime.now();
    }

    // Getters
    public ConversionMoneda getConversion() {
        return conversion;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    /**
     * Formatea la fecha y hora en formato legible
     */
    public String getFechaHoraFormateada() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaHora.format(formatter);
    }

    /**
     * toString que incluye la marca de tiempo
     */
    @Override
    public String toString() {
        Moneda origen = conversion.getMonedaOrigen();
        Moneda destino = conversion.getMonedaDestino();

        return String.format("[%s] %.2f %s → %.2f %s (Tasa: %.4f)",
                getFechaHoraFormateada(),
                origen.getMonto(),
                origen.getCodigo(),
                destino.getMonto(),
                destino.getCodigo(),
                conversion.getTasaConversion());
    }
}

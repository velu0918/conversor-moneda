package lad.com.alura.conversormoneda;

/**
 * Clase que representa una conversión entre dos monedas
 * Hereda de Moneda para aprovechar sus atributos
 */
public class ConversionMoneda extends Moneda {
    private Moneda monedaOrigen;
    private Moneda monedaDestino;
    private double tasaConversion;

    // Constructor
    public ConversionMoneda(Moneda origen, Moneda destino, double tasa) {
        this.monedaOrigen = origen;
        this.monedaDestino = destino;
        this.tasaConversion = tasa;
    }

    // Getters y Setters
    public Moneda getMonedaOrigen() {
        return monedaOrigen;
    }

    public void setMonedaOrigen(Moneda monedaOrigen) {
        this.monedaOrigen = monedaOrigen;
    }

    public Moneda getMonedaDestino() {
        return monedaDestino;
    }

    public void setMonedaDestino(Moneda monedaDestino) {
        this.monedaDestino = monedaDestino;
    }

    public double getTasaConversion() {
        return tasaConversion;
    }

    public void setTasaConversion(double tasaConversion) {
        this.tasaConversion = tasaConversion;
    }

    /**
     * Realiza la conversión y retorna el monto convertido
     */
    public double convertir() {
        double montoConvertido = monedaOrigen.getMonto() * tasaConversion;
        monedaDestino.setMonto(montoConvertido);
        return montoConvertido;
    }

    /**
     * toString muestra toda la información de la conversión
     */
    @Override
    public String toString() {
        return String.format(
                "Conversión: %.2f %s => %.2f %s (Tasa: %.4f)",
                monedaOrigen.getMonto(),
                monedaOrigen.getCodigo(),
                monedaDestino.getMonto(),
                monedaDestino.getCodigo(),
                tasaConversion
        );
    }
}

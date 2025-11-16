package lad.com.alura.conversormoneda;

/**
 * Clase que representa una moneda con encapsulamiento
 */
public class Moneda {
    private String codigo;
    private String nombre;
    private double monto;

    // Constructor vacío
    public Moneda() {
    }

    // Constructor con parámetros
    public Moneda(String codigo, String nombre, double monto) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.monto = monto;
    }

    // Getters y Setters (encapsulamiento)
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    // Método toString para representación en texto
    @Override
    public String toString() {
        return String.format("%.2f %s (%s)", monto, codigo, nombre);
    }
}
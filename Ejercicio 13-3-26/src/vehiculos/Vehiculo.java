
package vehiculos;

public abstract class Vehiculo {
    // Contador global con static
    private static int contadorVehiculos = 0;

    // Encapsulamiento estricto
    private String marca;
    private String modelo;
    private int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        setAnio(anio); // Validación en el setter
        contadorVehiculos++;
    }

    // Getters y Setters
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) {
        if (anio > 1885) {
            this.anio = anio;
        } else {
            throw new IllegalArgumentException("Año inválido para un vehículo.");
        }
    }

    public static int getTotalVehiculos() {
        return contadorVehiculos;
    }

    // Métodos abstractos obligatorios
    public abstract double calcularConsumo(double kilometros);
    public abstract void mostrarInfo();
}